package model;

import org.json.JSONObject;

import persistence.*;

// Represents required information at the match level
public class Match implements Writable {
    private PlayerMatch player1;
    private PlayerMatch player2;
    private String matchType; 
    private int games;
    private int maxAdvantages;
    private Boolean finishedStatus;
    private Game gameInstance;
    
    // REQUIRES: player1 and player2 should be non-empty string;
    //           match type is either "singles" or "doubles"
    // EFFECT: initialize new Match, setting names of the two players, match type, 
            //    initial game scores fo each player, and finished status as false
    public Match(String p1, String p2, String matchType) {
        player1 = new PlayerMatch(p1);
        player2 = new PlayerMatch(p2);
        this.matchType = matchType;
        finishedStatus = false;

    }


    public String getPlayer1() {
        return player1.getName();
    }

    public String getPlayer2() {
        return player2.getName();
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
        return player1.getScore();
    }

    public int getP2GameScore() {
        return player2.getScore();
    }

    public Statistics getP1Statistics() {
        return player1.getStatistics();
    }

    public Statistics getP2Statistics() {
        return player2.getStatistics();
    }

    public boolean getFinishedStatus() {
        return finishedStatus;
    }

    public Game getGameInstance() {
        return gameInstance;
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

    // MODIFIES: this
    // EFFECT: add 1 to a player's game score
    public void updateGameScore() {
        String winner = gameInstance.getWinner().getName();
        if (player1.getName().equals(winner)) {
            player1.addScore();
        } else {
            player2.addScore();
        }
    }

    // MODIFIES: this
    // EFFECT:  if one of the player's game score equals the set number of games, update finished status and return true
            //  otherwise return false 
    public boolean checkFinished() {
        if (getP1GameScore() == games || getP2GameScore() == games) {
            finishedStatus = true;
            return true;
        } else {
            return false;
        }
    }

    // EFFECT: returns the player with the higher game score
    public PlayerMatch getWinner() {
        if (getP1GameScore() > getP2GameScore()) {
            return player1;
        } else {
            return player2;
        }
    }


    // REQUIRES: input must be either 1 or 2
    // MODIFIES: this
    // EFFECT: create the first game, deteriming the server based on the input, then the receiver is the other player
    public void newGame(int server) {
        String serving;
        String receiving;
        if (server == 1) {
            serving = getPlayer1();
            receiving = getPlayer2();
        } else {
            serving = getPlayer2();
            receiving = getPlayer1();
        }

        gameInstance = new Game(serving, receiving, maxAdvantages);
    }


    // json persistence related methods
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        json.put("player1", player1.toJson());
        json.put("player2", player2.toJson());
        json.put("matchType", matchType);

        json.put("games", games);
        json.put("maxAdvantages", maxAdvantages);
        json.put("finishedStatus", finishedStatus);

        try {
            json.put("gameInstance", gameInstance.toJson());
        } catch (NullPointerException npe) {
            json.put("gameInstance", (Object) null);
        }
        
        return json;
    }

    // MODIFIES: this
    // EFFECt: initialize new match with field values passed in the parameters
    public Match(PlayerMatch p1, PlayerMatch p2, String mt, int games, int maxAds, boolean fs, Game gameInstance) {
        this.player1 = p1;
        this.player2 = p2;
        this.matchType = mt;

        this.games = games;
        this.maxAdvantages = maxAds;
        this.finishedStatus = fs;
        this.gameInstance = gameInstance;
    }

    

}
