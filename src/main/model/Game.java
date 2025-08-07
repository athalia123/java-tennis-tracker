package model;

import org.json.JSONObject;
import java.util.Map;

import persistence.Writable;

// keep track of game points and other relevant information
public class Game implements Writable {
    private int gameNumber;
    private PlayerGame server;
    private PlayerGame receiver;
    private GamePosition winner;
    private GamePosition advantage;
    private int advantageCount;
    private int maxAdvantages;

    // EFFECT: initialized Game instance for the match, with given serving, receving player names, 
    //         and given max advantages
    public Game(String serving, String receiving, int maxAds) {
        this.gameNumber = 1;
        this.server = new PlayerGame(serving, GamePosition.SERVING);
        this.receiver = new PlayerGame(receiving, GamePosition.RECEIVING);
        this.maxAdvantages = maxAds;
        
        advantage = null;
        winner = null;
        advantageCount = 0;
        
    }

    // MODIFIES: this
    // EFFECT: changes the point for the server
    public void serverWin() {
        if (pointSystem(server, receiver)) {
            setGameWinner(server);
        }

        Matches.logEvent("server points updated");
    } 

    // MODIFIES: this
    // EFFECT: changes the point for the receiver
    public void receiverWin() {
        if (pointSystem(receiver, server)) {
            setGameWinner(receiver);
        }

        Matches.logEvent("receiver points updated");
    }
    
    // REQUIRES: points >= 0
    // MODIFIES: points
    // EFFECT: ensures points are changed correctly;
    //         return true if winner is decided, otherwise false
    private boolean pointSystem(PlayerGame pointWinner, PlayerGame pointLoser) {
        int points = pointWinner.getPoints();
        int opponent = pointLoser.getPoints();
        boolean winningPoint = false;

        if (points == 0) {
            pointWinner.setPoints(15);
        } else if (points == 15) {
            pointWinner.setPoints(30);
        } else if (points == 30) {
            pointWinner.setPoints(40);
        } else if (points == 40) {
            if (opponent == 40) {
                // if advantageHandler is false, game is over
                if (!advantageHandler(pointWinner)) {
                    winningPoint = true;
                }
            } else {
                winningPoint = true;
            }
        }

        return winningPoint;

        // return false;
    }

    // MODIFIES: this
    // EFFECT: changes who holds the advantage; increment advantage count;
    //         returns true if advantage continues, false otherwise
    private boolean advantageHandler(PlayerGame pointWinner) {
        // no advantage possible, so sudden death, game ends
        if (maxAdvantages == 0) {
            return false;
        
        // advantage in play
        } else {
            // advantage holder exists
            if (advantage != null) {
                // winner holds advantage, so winner wins game, no more advantage possible
                if (advantage.equals(pointWinner.getPosition())) {
                    return false;
                // loser holds advantage, so advantage is lost, game continues
                } else {
                    advantage = null;
                    return true;
                }
            
            // no advantage holder
            } else {
                // advantage count less than maxAds, so winner gets advantage, ad count increments, game continues
                if (advantageCount < maxAdvantages) {
                    advantage = pointWinner.getPosition();
                    advantageCount++;
                    return true;
                
                // advantage count == max, so no more advantage possible, sudden death, game ends
                } else {
                    return false;
                }
            }

        }
        // return false;
    }

    // MODIFIES: this
    // EFFECT: sets the game winner
    public void setGameWinner(PlayerGame winner) {
        this.winner = winner.getPosition();
    }

    // MODIFIES: this
    // EFFECT: start a new game by incrementing the game number, swapping the server and receivers,
    //         setting the winner and advantage to null, and setting advntage count to zero
    public void resetToNewGame() {
        this.gameNumber++;

        server.reset();
        PlayerGame swap = server;
        receiver.reset();
        this.server = receiver;
        this.receiver = swap;

        advantage = null;
        winner = null;
        advantageCount = 0;

        Matches.logEvent("game reset for next round");
    }

    // getters
    public int getGameNumber() {
        return gameNumber;
    }


    public PlayerGame getServer() {
        return server;

    }

    public PlayerGame getReceiver() {
        return receiver;
    }

    // EFFECT: return the current points of the serving player
    public int getServerPoints() {
        return server.getPoints();
    }

    // EFFECT: return the current points of the receiving player
    public int getReceiverPoints() {
        return receiver.getPoints();
    }
    
    // EFFECT: return the current points of the player
    public int getPlayerPoints(String player) {
        if (server.getName().equals(player)) {
            return getServerPoints();
        } else {
            return getReceiverPoints();
        }
    }

    public PlayerGame getWinner() {
        return getPlayerGame(winner);
    }

    public PlayerGame getAdvantage() {
        return getPlayerGame(advantage);
    }

    public int getAdvantageCount() {
        return advantageCount;
    }

    public int getMaxAdvantage() {
        return maxAdvantages;
    }

    // EFFECT: returns the player game with the given position
    public PlayerGame getPlayerGame(GamePosition pos) {
        if (pos == GamePosition.SERVING) {
            return server;
        } else if (pos == GamePosition.RECEIVING) {
            return receiver;
        } else {
            return null;
        }
    }

    // EFFECT: returns true if player is server
    public boolean isServer(String player) {
        if (server.getName().equals(player)) {
            return true;
        } else {
            return false;
        }
    }

    
    // json persistence related methods
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        json.put("gameNumber", gameNumber);
        json.put("server", server.toJson());
        json.put("receiver", receiver.toJson());
    
        putJsonNullPossible(json, "winner", winner);
        putJsonNullPossible(json, "advantage", advantage);

        json.put("advantageCount", advantageCount);
        json.put("maxAdvantages", maxAdvantages);


        return json;
    }

    // EFFECT: add a new object to the json interpreter, where the object could be null
    private void putJsonNullPossible(JSONObject json, String keyString, GamePosition pos) {
        try {
            json.put(keyString, pos.toString());
        } catch (NullPointerException npe) {
            json.put(keyString, (Object) null);
        }
    }
    
    // EFFECT: initialized Game instance for the match, with given fields passed through paramsMap
    public Game(Map<String, Object> paramsMap) {
        gameNumber = (Integer) paramsMap.get("gameNumber");
        server = (PlayerGame) paramsMap.get("server");
        receiver = (PlayerGame) paramsMap.get("receiver");
        maxAdvantages = (Integer) paramsMap.get("maxAds");
        advantage = (GamePosition) paramsMap.get("advantage");
        winner = (GamePosition) paramsMap.get("winner");
        advantageCount = (Integer) paramsMap.get("adCount");
        System.out.println("managed to get to Game()");
    }


}
