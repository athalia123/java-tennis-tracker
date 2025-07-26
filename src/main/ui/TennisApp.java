package ui;

import model.Matches;
import model.Match;
import persistence.*;
import exceptions.IllegalInputException;

import java.io.FileNotFoundException;
import java.io.IOException;
// import java.io.*;
import java.util.Scanner;

// Tennis Match Tracker application
public class TennisApp {
    private Matches matches;
    private Scanner input;
    
    private static final String JSON_PATH = "./data/matches.json";    
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    
    // EFFECT: runs the application
    public TennisApp() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_PATH);
        jsonReader = new JsonReader(JSON_PATH);

        runTracker();
    }

    
    // MODIFIES: this
    // EFFECTS: processes user input
    private void runTracker() {

        boolean keepGoing = true;
        String command = null;

        init();
        
        
        loadReminder(command);
        

        while (keepGoing) {
            displayMenu();
            command = input.nextLine();
            command = command.toLowerCase();

            if (command.equals("q")) {
                saveReminder(command);

                keepGoing = false;

            } else {
                processCommand(command);
            }
        }

        System.out.println("\n Thank you for Visiting! :)");
    }

    // EFFECT: outputs a reminder to load matches
    private void loadReminder(String command) {
        boolean keepGoing;
        do {
            try {
                System.out.println("do you want to load recently saved matches? (y/n)");
                command = input.nextLine();
                command = command.toLowerCase();
                processCommandYN(command, "load");
                keepGoing = false;
            } catch (IllegalInputException e) {
                keepGoing = true;
            }
        } 
        while (keepGoing);
    }

    // EFFECT: outputs a reminder to save matches
    private void saveReminder(String command) {
        boolean keepGoing;
        do {
            try {
                System.out.println("do you want to save the current matches? (y/n)");
                command = input.nextLine();
                command = command.toLowerCase();
                processCommandYN(command, "save");
                keepGoing = false;
            } catch (IllegalInputException e) {
                keepGoing = true;
            }
        } 
        while (keepGoing);
    }

    // EFFECT: process user command for y/n; 
    //         throws IllegalInputException if command is not y or n 
    private void processCommandYN(String command, String type) throws IllegalInputException {
        if (command.equals("y")) {
            if (type.equals("save")) {
                saveMatches();
            } else if (type.equals("load")) {
                loadMatches();
            }
        } else if (command.equals("n")) {
            // do nothing
        } else {
            System.out.println("Try again, only input y or n");
            throw new IllegalInputException("Selection not valid... try again");
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("v")) {
            viewMatches();
        } else if (command.equals("c")) {
            createMatch();
        } else if (command.equals("s")) {
            saveMatches();
        } else if (command.equals("l")) {
            loadMatches();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // EFFECTS: display menu of options to user
    private void displayMenu() {
        System.out.println("\nActions:");
        System.out.println("\tv -> view all matches");
        System.out.println("\tc -> create a match");
        System.out.println("\ts -> save current matches to file");
        System.out.println("\tl -> load saved matches from file");
        System.out.println("\tq -> quit");
    }

    // EFFECT: display list of recorded tennis matches
    private void viewMatches() {
        System.out.println("LIST OF ALL MATCHES");
        System.out.println("number of matches: " + matches.getMatches().size());

        // add for loop to print through each match element
        for (Match m : matches.getMatches()) {
            int order = matches.getMatches().indexOf(m) + 1;
            System.out.println(order + ". " + m.getPlayer1() + " vs. " + m.getPlayer2() 
                    + handleFinishedStatus(m.getFinishedStatus()) 
                    + "  Score: " + m.getP1GameScore() + "-" + m.getP2GameScore());
        }

    }

    // EFFECT: displays appropriate text for the given status
    private String handleFinishedStatus(boolean status) {
        if (status) {
            return " --FINISHED MATCH--";
        } else {
            return " --ONGOING MATCH--";
        }
    }

    // EFFECT: create a match and add it to the list of  matches
    private void createMatch() {
        System.out.println("CREATE A MATCH");
    
        System.out.println("Name of Player 1: ");
        String p1 = input.nextLine();  // Read user input
        
        System.out.println("Name of Player 2: ");
        String p2 = input.nextLine(); 

        System.out.println("Match Type (singles/doubles): ");
        Boolean check = true;
        String matchType = input.nextLine();
        while (check) {
            if (correctMatchType(matchType)) {
                check = false;
            } else {
                System.out.print("try again, only input either singles or doubles \n");
                matchType = input.nextLine();
            }
        }
        matches.addNewMatch(p1, p2, matchType);

    }

    // EFFECT: return true if input is "singles" or "doubles", else false
    private Boolean correctMatchType(String mt) {
        // System.out.println("mt: " + mt);
        Boolean check = (mt.equals("singles") || mt.equals("doubles"));
        // System.out.println(check);
        return check;
    }

    // EFFECT: saves the current matches state to file
    private void saveMatches() {
        try {
            jsonWriter.open();
            jsonWriter.write(matches);
            jsonWriter.close();
            System.out.println("Saved all matches to " + JSON_PATH);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_PATH);
        }
    }

    // MODIFIES: this
    // EFFECT: loads matches from file
    private void loadMatches() {
        try {
            matches = jsonReader.read();
            System.out.println("Loaded all matches from " + JSON_PATH);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_PATH);
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes accounts
    private void init() {
        matches = new Matches();
        input = new Scanner(System.in);

        // input.useDelimiter("\r?\n|\r");
    }

    

}