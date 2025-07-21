// package model;

// // keep track of game points and other relevant information
// public class Game {
//     private String server;
//     private String receiver;
//     private int serverPoints;
//     private int receiverPoints;
//     private String winner;
//     private String advantage;
//     private int advantageCount;
//     private int maxAdvantages;

//     public Game(String serving, String receiving, int maxAds) {
//         this.server = serving;
//         this.receiver = receiving;
//         this.maxAdvantages = maxAds;
//         serverPoints = 0;
//         receiverPoints = 0;
//         advantageCount = 0;
//     }

//     // MODIFIES: this
//     // EFFECT: changes the point for the server
//     public void serverWin() {
//         if (pointSystem(serverPoints, receiverPoints, server)) {
//             setGameWinner(server);
//         }
//     }

//     // MODIFIES: this
//     // EFFECT: changes the point for the receiver
//     public void receiverWin() {
//         if (pointSystem(receiverPoints, serverPoints, receiver)) {
//             setGameWinner(receiver);
//         }
//     }
    
//     // REQUIRES: points >= 0
//     // MODIFIES: points
//     // EFFECT: ensures ponts are changed correctly;
//     //         return true if winner is decided, otherwise false
//     public boolean pointSystem(int points, int opponent, String pointWinner) {
//         boolean winningPoint = false;
//         if (points == 0) {
//             points = 15;
//         } else if (points == 15) {
//             points = 30;
//         } else if (points == 30) {
//             points = 40;
//         } else if (points == 40) {
//             if (opponent == 40) {
//                 if (!advantageHandler(pointWinner)) {
//                     winningPoint = true;
//                 }
//             } else {
//                 winningPoint = true;
//             }
//         }

//         return winningPoint;
//     }

//     // MODIFIES: this
//     // EFFECT: changes who holds the advantage; increment advantage count;
//     //         returns true if advantage continues, false otherwise
//     public boolean advantageHandler(String pointWinner) {
//         if (maxAdvantages == 0) {
//             return false;
//         } else {
//             if (advantage != null) {
//                 if (advantage == pointWinner) {
//                     return false;
//                 } else {
//                     advantage = null;
//                     return true;
//                 }
                
//             } else {
//                 if (advantageCount < maxAdvantages) {
//                     advantage = pointWinner;
//                     advantageCount++;
//                     return true;

//                 } else {
//                     return false;
//                 }
//             }

//         }
//     }

//     // MODIFIES: this
//     // EFFECT: sets the game winner
//     public void setGameWinner(String winner) {
//         this.winner = winner;
//     }

//     // getters
//     public int getServerPoints() {
//         return serverPoints;
//     }

//     public int getReceiverPoints() {
//         return receiverPoints;
//     }
    
//     // EFFECT: return the current points of the player input
//     public int getPlayerPoints(String player) {
//         return 0;
//     }

//     public String getWinner() {
//         return winner;
//     }

//     public String getAdvantage() {
//         return advantage;
//     }

//     public int getAdvantageCount() {
//         return advantageCount;
//     }

//     public int getMaxAdvantage() {
//         return maxAdvantages;
//     }



// }
