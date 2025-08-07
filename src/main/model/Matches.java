package model;

import java.util.ArrayList;


import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable; 

// Represents a list of matches
public class Matches implements Writable {
    private ArrayList<Match> matches;

    // EFFECT: create empty list of matches
    public Matches() {
        matches = new ArrayList<Match>();
    }

    // getters
    public ArrayList<Match> getMatches() {
        return matches;
    }

    // REQUIRES: player1 and player2 should be non-empty string;
    //           matchType is either "singles" or "doubles"
    // MODIFIES: this
    // EFFECT: creates new match and adds it to list of matches
    public void addNewMatch(String player1, String player2, String matchType) {
        Match match = new Match(player1, player2, matchType);
        this.matches.add(match);
        
        // this.logEvent("new match added to matches list");
    }

    // MODIFIES: this
    // EFFECT: adds the match to list of matches
    public void addNewMatch(Match match) {
        this.matches.add(match);
        this.logEvent("match added to matches list");
    }

    // REQUIRES: index >= 0
    // MODIFIES: this
    // EFFECT: removes the match at given index of matches array
    public void removeMatch(int index) {
        matches.remove(index);

        logEvent("match removed from matches list");
    }

    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("matches", matchesToJson());
        return json;
    }

    // EFFECTS: returns list of matches as a JSON array
    private JSONArray matchesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Match m : matches) {
            jsonArray.put(m.toJson());
        }

        return jsonArray;
    }


    // EVENT LOGGING
    // EFFECT: log event with the given description
    public static void logEvent(String desc) {
        EventLog.getInstance().logEvent(new Event(desc));
    }
    


    
    

    


}
