package model;

import java.util.Map;

import org.json.JSONObject;

import persistence.Writable;

import java.util.HashMap;

public class Statistics implements Writable {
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
        if (ace) {
            aces++;
        }
        if (serve.equals(SERVE_1ST_IN)) {
            serve1stIn++;
            if (won) {
                serve1stInWon++;
            }
        } else if (serve.equals(SERVE_2ND_IN)) {
            serve2ndIn++;
            if (won) {
                serve2ndInWon++;
            }
        } else {
            doubleFaults++;
        }

        Matches.logEvent("serves statistics updated");
    }

    // EFFECT: returns the statistics summary for the current state
    public Map<String, Integer> generateStats() {
        Map<String, Integer> statMap = new HashMap<>();

        statMap.put(ACE, aces);
        statMap.put(DOUBLE_FAULT, doubleFaults);
        statMap.put(SERVE_1ST_WON, percentage(serve1stInWon, serve1stIn));
        statMap.put(SERVE_2ND_WON, percentage(serve2ndInWon, serve2ndIn));

        return statMap;
    }

    // EFFECT: return the percentage value (out of 100) for the given numerator and denomenator
    private int percentage(double numerator, double denomenator) {
        if (denomenator == 0) {
            return 0;
        }
        
        double percent = numerator / denomenator;
        percent *= 100;
        int percentFinal = (int) Math.round(percent);
        return percentFinal;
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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        json.put(ACE, aces);
        json.put(DOUBLE_FAULT, doubleFaults);
        json.put(SERVE_1ST_IN, serve1stIn);
        json.put(SERVE_1ST_WON, serve1stInWon);
        json.put(SERVE_2ND_IN, serve2ndIn);
        json.put(SERVE_2ND_WON, serve2ndInWon);

        return json;
    }

    // EFFECT: initialize new statistics with fields passed through params map
    public Statistics(Map<String, Integer> paramsMap) {
        aces = paramsMap.get(ACE);
        doubleFaults = paramsMap.get(DOUBLE_FAULT);
        serve1stInWon = paramsMap.get(SERVE_1ST_WON);
        serve1stIn = paramsMap.get(SERVE_1ST_IN);
        serve2ndInWon = paramsMap.get(SERVE_2ND_WON);
        serve2ndIn = paramsMap.get(SERVE_2ND_IN);
    }
}
