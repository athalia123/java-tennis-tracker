package model;


public class Match {
    private String player1;
    private String player2;
    private String matchType; 
    private int games;
    private int maxAdvantages;
    
    // REQUIRES: player1 and player2 should be non-empty string;
    //           match type is either "singles" or "doubles"
    // EFFECT: initialize new Match, setting names of the two players and match type
    public Match(String p1, String p2, String matchType) {
        player1 = p1;
        player2 = p2;
        this.matchType = matchType;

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
}
