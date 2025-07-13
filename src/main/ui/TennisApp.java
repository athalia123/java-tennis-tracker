package ui;

import java.util.Scanner;

// Tennis Match Tracker application
public class TennisApp {
    private Scanner input;
    
    // EFFECT: runs the application
    public TennisApp() {
        runTracker();
    }

    private void runTracker() {
        input = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Enter username");

        String userName = input.nextLine();  // Read user input
        System.out.println("Username is: " + userName);
    }
}
