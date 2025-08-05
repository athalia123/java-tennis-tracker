package model;

import java.util.Map;
import java.util.HashMap;

public class Statistics {
    private int aces;
    private int doubleFaults;
    private int serve1stInWon;
    private int serve1stIn;
    private int serve2ndInWon;
    private int serve2ndIn;
    // private int breakPoints; // get this data from Game, through PlayerGame
    // private int breakPointsWon;

    // EFFECT: initializes data tracking for a player to generate statistics
    public Statistics() {
        aces = 0;
        doubleFaults = 0;
        serve1stIn = 0;
        serve1stInWon = 0;
        serve2ndIn = 0;
        serve2ndInWon = 0;
    }

    // MODIFIES: this
    // EFFECT: adds the data passed in the map to the associated fields
    public void addStats(Map<String, Integer> statsMap) {

    }

    // EFFECT: returns the statistics summary for the current state
    public Map<String, Integer> generateStats() {
        
        return new HashMap<>();
    }

    // EFFECT: return the percentage value (out of 100) for the given numerator and denomenator
    private int percentage(int numerator, int denomenator) {
        
        return 0;
    }

}
