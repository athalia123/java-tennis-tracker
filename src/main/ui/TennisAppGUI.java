package ui;

import model.Matches;
// import model.Match;
// import persistence.*;
// import exceptions.IllegalInputException;

import javax.swing.*;
import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
// import java.util.Scanner;

@SuppressWarnings("serial")
public class TennisAppGUI extends JFrame { 
    private Matches matches;
    // private Scanner input;
    
    // private static final String JSON_PATH = "./data/matches.json";    
    // private JsonWriter jsonWriter;
    // private JsonReader jsonReader;
    
    private MainPageGUI mainPage;
    private static final int WIDTH = 400;
    private static final int HEIGHT = 325;
    
    // EFFECT: runs the application
    public TennisAppGUI() throws FileNotFoundException {
        // jsonWriter = new JsonWriter(JSON_PATH);
        // jsonReader = new JsonReader(JSON_PATH);
        super("Tennis Match Tracker UI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(WIDTH,HEIGHT));

        matches = new Matches();


        showMainPage();




        pack();
		setVisible(true);
    }

    // EFFECT: shows the main page
    public void showMainPage() {
        mainPage = new MainPageGUI(matches);
        add(mainPage);
    }



    
}
