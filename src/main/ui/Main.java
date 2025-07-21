package ui;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws Exception {        
        try {
            System.out.println("\n Welcome to my project!");
            new TennisApp();   
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }

}
