package model;

// keep track of game points and other relevant information
public class Game {
    private int gameNumber;
    private PlayerGame server;
    private PlayerGame receiver;
    private String winner;
    private String advantage;
    private int advantageCount;
    private final int MAX_ADVANTAGES;

    public Game(String serving, String receiving, int maxAds) {
        this.gameNumber = 1;
        this.server = new PlayerGame(serving, GamePosition.SERVING);
        this.receiver = new PlayerGame(receiving, GamePosition.RECEIVING);
        this.MAX_ADVANTAGES = maxAds;
        advantageCount = 0;
    }


    // MODIFIES: this
    // EFFECT: changes the point for the server
    public void serverWin() {
        // if (pointSystem(serverPoints, receiverPoints, server)) {
        //     setGameWinner(server);
        // }
    }

    // MODIFIES: this
    // EFFECT: changes the point for the receiver
    public void receiverWin() {
        // if (pointSystem(receiverPoints, serverPoints, receiver)) {
        //     setGameWinner(receiver);
        // }
    }
    
    // REQUIRES: points >= 0
    // MODIFIES: points
    // EFFECT: ensures ponts are changed correctly;
    //         return true if winner is decided, otherwise false
    public boolean pointSystem(int points, int opponent, String pointWinner) {
        // boolean winningPoint = false;
        // if (points == 0) {
        //     points = 15;
        // } else if (points == 15) {
        //     points = 30;
        // } else if (points == 30) {
        //     points = 40;
        // } else if (points == 40) {
        //     if (opponent == 40) {
        //         if (!advantageHandler(pointWinner)) {
        //             winningPoint = true;
        //         }
        //     } else {
        //         winningPoint = true;
        //     }
        // }

        // return winningPoint;

        return false;
    }

    // MODIFIES: this
    // EFFECT: changes who holds the advantage; increment advantage count;
    //         returns true if advantage continues, false otherwise
    public boolean advantageHandler(String pointWinner) {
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
    public void setGameWinner(String winner) {
        this.winner = winner;
    }

    // MODIFIES: this
    // EFFECT: start a new game by incrementing the game number, swapping the server and receivers,
    //         setting the winner and advantage to null, and setting advntage count to zero
    public void resetToNewGame() {
        // TODO !!!
    }

    // getters
    // EFFECT: return the current points of the serving player
    public int getServerPoints() {
        return 0;
    }
    // EFFECT: return the current points of the receiving player
    public int getReceiverPoints() {
        return 0;
    }
    
    // EFFECT: return the current points of the player
    public int getPlayerPoints(String player) {
        return 0;
    }

    public String getWinner() {
        return winner;
    }

    public String getAdvantage() {
        return advantage;
    }

    public int getAdvantageCount() {
        return advantageCount;
    }

    public int getMaxAdvantage() {
        return MAX_ADVANTAGES;
    }



}
