package persistence;

import model.*;
import org.json.JSONObject;


import java.io.*;

// Represents a writer that writes JSON representation of matches to file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of matches to file
    public void write(Matches ms) {
        JSONObject json = ms.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }

    
    // REQUIRES: matches to be initialized
    // EFFECT: saves the current matches state to file
    public void saveMatches(Matches matches) {
        try {
            open();
            write(matches);
            close();
            System.out.println("Saved all matches to " + destination);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + destination);
        }
    }
}
