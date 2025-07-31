package ui;

import model.Matches;
import model.Match;
import persistence.*;
import exceptions.IllegalInputException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TennisAppGUI extends JFrame {
    private static final String STATUS_OK = "System OK";
	private JLabel statusLabel;
    
    private Matches matches;
    private Scanner input;
    
    // private static final String JSON_PATH = "./data/matches.json";    
    // private JsonWriter jsonWriter;
    // private JsonReader jsonReader;
    
    // EFFECT: runs the application
    public TennisAppGUI() throws FileNotFoundException {
        // jsonWriter = new JsonWriter(JSON_PATH);
        // jsonReader = new JsonReader(JSON_PATH);

        super("Tennis Match Tracker UI");


    }



    
}
