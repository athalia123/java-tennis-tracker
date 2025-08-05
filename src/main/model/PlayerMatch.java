package model;

import org.json.JSONObject;

import persistence.*;

// Represents player information required at the match level
public class PlayerMatch implements Writable {
    private String name;
    private int score;
    

    // TODO: add statistics
    // TODO: update data persistence to include statistics

    // REQUIRES: name should non-empty string
    // EFFECt: initialize new player with a name and score of 0
    public PlayerMatch(String name) {
        this.name = name;
        score = 0;
    }

    // MODIFIES: this
    // EFFECt: initialize new player with field values passed in the paramsMap
    public PlayerMatch(String name, int score) {
        this.name = name;
        this.score = score;
    }
    
    

    // MODIFIES: this
    // EFFECT: increments the player's score
    public void addScore() {
        score++;
    }

    // getters
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        json.put("name", name);
        json.put("score", score);

        return json;
    }


    

}