package model;

// keep track of game points and other relevant information
public class Game {
    private int gameNumber;
    private PlayerGame server;
    private PlayerGame receiver;
    private PlayerGame winner;
    private PlayerGame advantage;
    private int advantageCount;
    private final int MAX_ADVANTAGES;

    public Game(String serving, String receiving, int maxAds) {
        this.gameNumber = 1;
        this.server = new PlayerGame(serving, GamePosition.SERVING);
        this.receiver = new PlayerGame(receiving, GamePosition.RECEIVING);
        this.MAX_ADVANTAGES = maxAds;
        
        advantage = null;
        winner = null;
        advantageCount = 0;
        
    }

    // TODO: figure out how a point winner can be determined

    // MODIFIES: this
    // EFFECT: changes the point for the server
    public void serverWin() {
        if (pointSystem(server, receiver)) {
            setGameWinner(server);
        }
    } 

    // MODIFIES: this
    // EFFECT: changes the point for the receiver
    public void receiverWin() {
        if (pointSystem(receiver, server)) {
            setGameWinner(receiver);
        }
    }
    
    // REQUIRES: points >= 0
    // MODIFIES: points
    // EFFECT: ensures points are changed correctly;
    //         return true if winner is decided, otherwise false
    public boolean pointSystem(PlayerGame pointWinner, PlayerGame pointLoser) {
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
    public boolean advantageHandler(PlayerGame pointWinner) {
        // if (MAX_ADVANTAGES == 0) {
        //     return false;
        // } else {
        //     if (advantage != null) {
        //         if (advantage.equals(pointWinner)) {
        //             return false;
        //         } else {
        //             advantage = null;
        //             return true;
        //         }
                
        //     } else {
        //         if (advantageCount < MAX_ADVANTAGES) {
        //             advantage = pointWinner;
        //             advantageCount++;
        //             return true;

        //         } else {
        //             return false;
        //         }
        //     }

        // }
        return false;
    }

    // MODIFIES: this
    // EFFECT: sets the game winner
    public void setGameWinner(PlayerGame winner) {
        this.winner = winner;
    }

    // MODIFIES: this
    // EFFECT: start a new game by incrementing the game number, swapping the server and receivers,
    //         setting the winner and advantage to null, and setting advntage count to zero
    public void resetToNewGame() {
        // TODO !!!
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

        return 0;
    }

    public PlayerGame getWinner() {
        return winner;
    }

    public PlayerGame getAdvantage() {
        return advantage;
    }

    public int getAdvantageCount() {
        return advantageCount;
    }

    public int getMaxAdvantage() {
        return MAX_ADVANTAGES;
    }



}
