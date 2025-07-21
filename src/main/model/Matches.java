package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject; 

// list of matches
public class Matches {
    private ArrayList<Match> matches;

    // EFFECT: create empty list of matches
    public Matches() {
        matches = new ArrayList<Match>();
    }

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
    }


    // EFFECTS: returns list of matches as a JSON array
    private JSONArray matchesToJson() {
        JSONArray jsonArray = new JSONArray();

        // for (Thingy t : thingies) {
        //     jsonArray.put(t.toJson());
        // }

        return jsonArray;
    }


}
