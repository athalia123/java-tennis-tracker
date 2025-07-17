package ui;

import model.Matches;
import model.Match;

// import java.io.*;
import java.util.Scanner;

// Tennis Match Tracker application
public class TennisApp {
    private Matches matches;
    private Scanner input;
    
    // EFFECT: runs the application
    public TennisApp() {
        runTracker();
    }

    
    // MODIFIES: this
    // EFFECTS: processes user input
    private void runTracker() {

        boolean keepGoing = true;
        String command = null;

        init();

        while (keepGoing) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\n Thank you for Visiting! :)");





        // input = new Scanner(System.in);  // Create a Scanner object
        // System.out.println("Enter username");

        // String userName = input.nextLine();  // Read user input
        // System.out.println("Username is: " + userName);
    }


    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommand(String command) {
        if (command.equals("v")) {
            viewMatches();
        } else if (command.equals("c")) {
            createMatch();
        } else {
            System.out.println("Selection not valid...");
        }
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

    private String handleFinishedStatus(boolean status) {
        if (status) {
            return " --MATCH FINISHED--";
        } else {
            return " --MATCH NOT FINISHED--";
        }
    }

    // EFFECT: create a match and add it to the list of  matches
    private void createMatch() {
        System.out.println("CREATE A MATCH");

        // System.out.println("number of matches: " + matches.getMatches().size());
        try (Scanner mInput = new Scanner(System.in);) { // Create a Scanner object
            System.out.println("Name of Player 1: ");
            String p1 = mInput.nextLine();  // Read user input
            
            System.out.println("Name of Player 2: ");
            String p2 = mInput.nextLine(); 

            System.out.println("Match Type (singles/doubles): ");
            Boolean check = true;
            String matchType = mInput.nextLine();
            while (check) {
                if (correctMatchType(matchType)) {
                    check = false;
                } else {
                    System.out.print("try again, only input either singles or doubles \n");
                    matchType = mInput.nextLine();
                }
            }
            matches.addNewMatch(p1, p2, matchType);
        }
    }

    // EFFECT: return true if input is "singles" or "doubles", else false
    private Boolean correctMatchType(String mt) {
        // System.out.println("mt: " + mt);
        Boolean check = (mt.equals("singles") || mt.equals("doubles"));
        // System.out.println(check);
        return check;
    }

    // MODIFIES: this
    // EFFECTS: initializes accounts
    private void init() {
        matches = new Matches();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // EFFECTS: display menu of options to user
    private void displayMenu() {
        System.out.println("\nActions:");
        System.out.println("\tv -> view all matches");
        System.out.println("\tc -> create a match");
        System.out.println("\tq -> quit");
    }

}