package model;

import persistence.*;

// player information required at the match level
public class PlayerMatch {
    String name;
    int score;

    // REQUIRES: name should non-empty string
    // EFFECt: initialize new player with a name and score of 0
    public PlayerMatch(String name) {
        this.name = name;
        score = 0;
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



}