package model;


public class Match {
    public String player1;
    public String player2;
    public String matchType; 
    public int games;
    public int maxAdvantages;
    
    // REQUIRES: player1 and player2 should be non-empty string;
    //           match type is either "singles" or "doubles"
    // EFFECT: initialize new Match, setting names of the two players and match type
    public Match (String p1, String p2, String matchType) {
        player1 = p1;
        player2 = p2;
        this.matchType = matchType;

    }

    // REQUIRES: games > 0
    // MODIFIES: this
    // EFFECT: sets the number of games intended to play in the match
    public void setGames(int games) {
        // stub
    }

    // REQUIRES: advantages > 0
    // MODIFIES: this
    // EFFECT: sets the number of maximum advantages intended to play in the match
    public void setMaxAdvantages(int advantages) {
        // stub
    }
}
