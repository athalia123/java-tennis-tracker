package model;

import org.json.JSONObject;

import persistence.*;

public class Match implements Writable {
    private String player1;
    private String player2;
    private String matchType; 
    private int games;
    private int maxAdvantages;
    private int p1GameScore;
    private int p2GameScore;
    private Boolean finishedStatus;
    
    // REQUIRES: player1 and player2 should be non-empty string;
    //           match type is either "singles" or "doubles"
    // EFFECT: initialize new Match, setting names of the two players, match type, 
            //    initial game scores fo each player, and finished status as false
    public Match(String p1, String p2, String matchType) {
        player1 = p1;
        player2 = p2;
        this.matchType = matchType;
        p1GameScore = 0;
        p2GameScore = 0;
        finishedStatus = false;

    }

    public String getPlayer1() {
        return player1;
    }

    public String getPlayer2() {
        return player2;
    }
    
    public String getMatchType() {
        return matchType;
    }

    public int getGames() {
        return games;
    }

    public int getMaxAdvantages() {
        return maxAdvantages;
    }

    public int getP1GameScore() {
        return p1GameScore;
    }

    public int getP2GameScore() {
        return p2GameScore;
    }

    public boolean getFinishedStatus() {
        return finishedStatus;
    }



    // REQUIRES: games > 0
    // MODIFIES: this
    // EFFECT: sets the number of games intended to play in the match
    public void setGames(int games) {
        this.games = games;
    }

    // REQUIRES: advantages > 0
    // MODIFIES: this
    // EFFECT: sets the number of maximum advantages intended to play in the match
    public void setMaxAdvantages(int advantages) {
        this.maxAdvantages = advantages;
    }

    // // MODIFIES: this
    // // EFFECT: add 1 to a player's game score depending on game outcome, 
    // //         then update finished status if needed
    // public void updateGameScore() {
    //     // stub
    // }

    // // MODIFIES: this
    // // EFFECt: change finished status to true if one of the player's game score
    // //         equals the set number of games
    // public void updateFinishedStatus() {
    //     // stub
    // }



    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        // json.put("name", name);
        // json.put("category", category);

        json.put("player1", player1);
        json.put("player2", player2);
        json.put("matchType", matchType);

        json.put("games", games);
        json.put("maxAdvantages", maxAdvantages);
        json.put("p1GameScore", p1GameScore);
        json.put("p2GameScore", p2GameScore);
        json.put("finishedStatus", finishedStatus);

        return json;
    }
}
