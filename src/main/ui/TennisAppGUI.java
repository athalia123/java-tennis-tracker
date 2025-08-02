package ui;

import model.Matches;
// import model.Match;
import persistence.*;
// import exceptions.IllegalInputException;

import javax.swing.*;
import javax.swing.border.MatteBorder;

import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
// import java.io.IOException;

@SuppressWarnings("serial")
public class TennisAppGUI extends JFrame { 
    private Matches matches;
    // private Scanner input;
    
    // private static final String JSON_PATH = "./data/matches.json";    
    // private JsonWriter jsonWriter;
    // private JsonReader jsonReader;
    
    private JMenuBar menuBar;
    private MainPageGUI mainPage;
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    
    // EFFECT: runs the application
    public TennisAppGUI() throws FileNotFoundException {
        super("Tennis Match Tracker UI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(WIDTH,HEIGHT));

        // jsonWriter = new JsonWriter(JSON_PATH);
        // jsonReader = new JsonReader(JSON_PATH);
        matches = new Matches();

        showTopMenuBar();
        showMainPage();


        // pack();
		setVisible(true);
    }

    // EFFECT: shows the main page
    private void showMainPage() {
        mainPage = new MainPageGUI(matches);
        add(mainPage);
    }

    // EFFECT: show the menu bar at the top (contains buttons to save and load data)
    private void showTopMenuBar() {
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        
        JMenu menuSaveLoad = new JMenu("Save and Load Actions");
        JMenuItem save = new JMenuItem("Save to file");
        JMenuItem load = new JMenuItem("Load from file");

        MatteBorder border = BorderFactory.createMatteBorder(1,1,1,1,
                                                          Color.BLACK);
        menuBar.setBorder(border);
        menuSaveLoad.setBorder(border);

        menuBar.add(menuSaveLoad);
        menuSaveLoad.add(save);
        menuSaveLoad.add(load);

    
        // Container contentPane = getContentPane();
        // contentPane.setBackground(Color.WHITE); //contrasting bg
        // contentPane.add(menuBar,
        //                 BorderLayout.LINE_START);

        
        menuBar.setVisible(true);
    }

    
    // public void saveMatches() {
    //     try {
    //         jsonWriter.open();
    //         jsonWriter.write(matches);
    //         jsonWriter.close();
    //         System.out.println("Saved all matches to " + JSON_PATH);
    //     } catch (FileNotFoundException e) {
    //         System.out.println("Unable to write to file: " + JSON_PATH);
    //     }
    // }

    // // MODIFIES: this
    // // EFFECT: loads matches from file
    // public void loadMatches() {
    //     try {
    //         matches = jsonReader.read();
    //         System.out.println("Loaded all matches from " + JSON_PATH);
    //     } catch (IOException e) {
    //       // EFFECT: saves the current matches state to file  System.out.println("Unable to read from file: " + JSON_PATH);
    //     }
    // }





    
}
