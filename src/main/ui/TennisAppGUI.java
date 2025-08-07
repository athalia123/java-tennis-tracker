package ui;

import model.EventLog;
import model.Event;
import model.Match;
import model.Matches;
import persistence.*;
// import exceptions.IllegalInputException;

import javax.swing.*;
import javax.swing.border.MatteBorder;

import exceptions.CancelledActionException;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TennisAppGUI extends JFrame implements ActionListener, WindowListener { 
    private Matches matches;
    
    private static final String JSON_PATH = "./data/matches1.json";    
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    
    private JMenuBar menuBar;
    private MainPageGUI mainPage;
    private RecordMatchGUI recordMatchPage;
    public static final int WIDTH = 400;
    public static final int HEIGHT = 400;
    
    // EFFECT: runs the application
    public TennisAppGUI() throws FileNotFoundException {
        super("Tennis Match Tracker UI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(WIDTH,HEIGHT));
        
        addWindowListener(this);

        jsonWriter = new JsonWriter(JSON_PATH);
        jsonReader = new JsonReader(JSON_PATH);
        matches = new Matches();

        showTopMenuBar();
        showMainPage();
        
        pack();
        setVisible(true);
        mainPage.displayInstructions();
    }

    // EFFECT: shows the main page
    private void showMainPage() {
        mainPage = new MainPageGUI(matches, this);
        add(mainPage);
    }

    // EFFECT: show the menu bar at the top (contains buttons to save and load data)
    private void showTopMenuBar() {
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        JMenu menuSaveLoad = new JMenu("Save and Load Actions");
        JMenuItem save = new JMenuItem("Save data to file");
        save.setActionCommand("write");
        JMenuItem load = new JMenuItem("Load data from file");
        load.setActionCommand("read");

        MatteBorder border = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
        menuBar.setBorder(border);
        menuSaveLoad.setBorder(border);

        menuBar.add(menuSaveLoad);
        menuSaveLoad.add(save);
        menuSaveLoad.add(load);

        save.addActionListener(this);
        load.addActionListener(this);

    }

     /** Listens to buttons  */
    // EFFECT: listens for an action;
    //          write matches to file if command is "write", 
    //          read matches from file if command is "read"
    //          otherwise get the page to record selected match
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("write")) {
            jsonWriter.saveMatches(matches);
        } else if (e.getActionCommand().equals("read")) {
            loadMatches();
        } 
    }

    // EFFECT: create page to record a match,
    //         create choose server page if match has no game instance 
    //         otherwise create page to record a match
    public void recordMatch(Match match) {
        if (match.getGameInstance() == null) {
            System.out.println("need to choose a server");
            try {
                new ChooseServerGUI(match);
                createRecordMatchPage(match);
            } catch (CancelledActionException cae) {
                // do nothing
            }
        } else {
            System.out.print("continue recording a match"); 
            createRecordMatchPage(match);
        }        
    }

    // MODIFIES: this
    // EFFECT: create record match page usign given match
    private void createRecordMatchPage(Match match) {
        recordMatchPage = new RecordMatchGUI(match, this);
        remove(mainPage);
        add(recordMatchPage);
        revalidate();
        repaint();     
    }

    // MODIFIES: this
    // EFFECT: create main page if match is finished or cancel action is true
    //          otherwise create a record match page for the next point
    public void nextPoint(Match match, boolean cancel) {
        remove(recordMatchPage);

        if (match.checkFinished() || cancel == true) {
            showMainPage();
        } else {
            recordMatchPage = new RecordMatchGUI(match, this);
            add(recordMatchPage);   
        }

        revalidate();
        repaint();  
    }

    // MODIFIES: this
    // EFFECT: loads matches from file
    private void loadMatches() {
        try {
            this.matches = jsonReader.read();
            System.out.println("load matches: " + matches.getMatches().get(0).getPlayer1());
            
            // refreshes the match list in main page GUI with the updated matches
            mainPage.updateMatches(matches);
            mainPage.resetMatchList();
            revalidate();
            repaint();

            System.out.println("Loaded all matches from " + JSON_PATH);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_PATH);
        }
    }


    // Window Listener related

    // EFFECT: print all event log
    public void windowClosed(WindowEvent e) {
        // System.out.println("APP CLOSED, EVENT LOG: ");
        // for (Event event : EventLog.getInstance()) {
        //     System.out.println(event.toString());
        // }
    }

    public void windowClosing(WindowEvent e) {
        //This will only be seen on standard output.
        // displayMessage("WindowListener method called: windowClosed.");
        System.out.println("\n APPLICATION CLOSED, EVENT LOG: ");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
        }
    }

    public void windowOpened(WindowEvent e) {
        // displayMessage("WindowListener method called: windowOpened.");
    }

    public void windowIconified(WindowEvent e) {
        // displayMessage("WindowListener method called: windowIconified.");
    }

    public void windowDeiconified(WindowEvent e) {
        // displayMessage("WindowListener method called: windowDeiconified.");
    }

    public void windowActivated(WindowEvent e) {
        // displayMessage("WindowListener method called: windowActivated.");
    }

    public void windowDeactivated(WindowEvent e) {
        // displayMessage("WindowListener method called: windowDeactivated.");
    }



    
}
