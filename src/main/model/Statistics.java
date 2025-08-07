package model;

import java.util.Map;
import java.util.HashMap;

public class Statistics {
    public static final String ACE = "ace";
    public static final String DOUBLE_FAULT = "double fault";
    public static final String SERVE_1ST_IN = "serve 1st in";
    public static final String SERVE_1ST_WON = "serve 1st won";
    public static final String SERVE_2ND_IN = "serve 2nd in";
    public static final String SERVE_2ND_WON = "serve 2nd won";
    private int aces; //get this through PlayerMatch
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
    // EFFECT: increments the data passed in the map to the associated fields
    //          increment aces if ace is true,
    //          increment associated serve field,
    //          increment associated serve won field if won is true
    public void addServeStats(Boolean ace, String serve, boolean won) {

    }

    // EFFECT: returns the statistics summary for the current state
    public Map<String, Integer> generateStats() {
        
        return new HashMap<>();
    }

    // EFFECT: return the percentage value (out of 100) for the given numerator and denomenator
    private int percentage(int numerator, int denomenator) {
        
        return 0;
    }

    // getters
    public int getAces() {
        return aces;
    }

    public int getDoubleFaults() {
        return doubleFaults;
    }

    public int getServe1stInWon() {
        return serve1stInWon;
    }

    public int getServe1stIn() {
        return serve1stIn;
    }

    public int getServe2ndInWon() {
        return serve2ndInWon;
    }

    public int getServe2ndIn() {
        return serve2ndIn;
    }

    
}
