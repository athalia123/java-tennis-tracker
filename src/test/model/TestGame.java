package model;

import static org.junit.Assert.assertNull;
// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;


public class TestGame {
    private Game game0;
    private Game game1;
    private Game game2;
    private PlayerGame server;
    private PlayerGame receiver;

    @BeforeEach
    void runBefore() {
        game0 = new Game("Chalamet", "Ferguson", 0);
        game1 = new Game("Holland", "Zendaya", 1);
        game2 = new Game("Walker", "Aryan", 2);
    }

    @Test
    void testConstructor() {
        assertEquals("Chalamet", game0.getServer().getName());
        assertEquals(0, game0.getServerPoints());
        assertEquals("Ferguson", game0.getReceiver().getName());
        assertEquals(0, game0.getReceiverPoints());
        assertEquals(0, game0.getAdvantageCount());
        assertNull(game0.getWinner());
        assertNull(game0.getAdvantage());
        assertEquals(1, game0.getGameNumber());

        assertEquals(0, game0.getMaxAdvantage());
        assertEquals(1, game1.getMaxAdvantage());
        assertEquals(2, game2.getMaxAdvantage());
    }

    @Test
    void testServerWinFirstPoint() {
        game0.serverWin();
        assertEquals(15, game0.getServerPoints());
        assertEquals(0, game0.getReceiverPoints());


    }

    @Test
    void testReceiverWinFirstPoint() {
        game0.receiverWin();
        assertEquals(0, game0.getServerPoints());
        assertEquals(15, game0.getReceiverPoints());

    }

    @Test
    void testServerWinsMultiplePoints() {
        game0.serverWin();
        assertEquals(15, game0.getServerPoints());
        assertEquals(0, game0.getReceiverPoints());
        game0.serverWin();
        assertEquals(30, game0.getServerPoints());
        assertEquals(0, game0.getReceiverPoints());
        game0.receiverWin();
        assertEquals(30, game0.getServerPoints());
        assertEquals(15, game0.getReceiverPoints());
        game0.serverWin();
        assertEquals(40, game0.getServerPoints());
        assertEquals(15, game0.getReceiverPoints());

        game0.serverWin();
        assertEquals("Chalamet", game0.getWinner().getName());
        assertEquals(game0.getServer(), game0.getWinner());       

    }

    @Test
    void testReceiverWinMultiplePoints() {
        assertEquals(0, game0.getServerPoints());
        assertEquals(0, game0.getReceiverPoints());
        game0.receiverWin();
        assertEquals(0, game0.getServerPoints());
        assertEquals(15, game0.getReceiverPoints());
        game0.receiverWin();
        assertEquals(0, game0.getServerPoints());
        assertEquals(30, game0.getReceiverPoints());
        game0.serverWin();
        assertEquals(15, game0.getServerPoints());
        assertEquals(30, game0.getReceiverPoints());    
        game0.receiverWin();
        assertEquals(15, game0.getServerPoints());
        assertEquals(40, game0.getReceiverPoints());

        game0.receiverWin();
        assertEquals("Ferguson", game0.getWinner().getName());
        assertEquals(game0.getReceiver(), game0.getWinner());


    }

    @Test
    void testServerWinsNoAd() {
        game0.serverWin(); // 15-0
        game0.receiverWin(); // 15-15
        game0.receiverWin(); // 15-30
        game0.serverWin(); // 30-30
        game0.serverWin(); // 40-30
        game0.receiverWin(); // 40-40
        game0.serverWin();
        
        assertNull(game0.getAdvantage());
        assertEquals(0, game0.getAdvantageCount());

        assertEquals("Chalamet", game0.getWinner().getName());
        assertEquals(game0.getServer(), game0.getWinner());
        

    }

    @Test
    void testReceiverWinsNoAd() {
        game0.serverWin(); // 15-0
        game0.serverWin(); // 30-0
        game0.receiverWin(); // 30-15
        game0.receiverWin(); // 30-30
        game0.receiverWin(); // 30-40
        game0.serverWin(); // 40-40
        game0.receiverWin();

        assertNull(game0.getAdvantage());
        assertEquals(0, game0.getAdvantageCount());

        assertEquals("Ferguson", game0.getWinner().getName());
        assertEquals(game0.getReceiver(), game0.getWinner());

    }

    @Test
    void testServerWinsOneAd() {
        server = game1.getServer();
        receiver = game1.getReceiver();

        game1.serverWin(); // 15-0
        game1.serverWin(); // 30-0
        game1.serverWin(); // 40-0
        game1.receiverWin(); // 40-15
        game1.receiverWin(); // 40-30    
        game1.receiverWin(); // 40-40
        assertNull(game1.getAdvantage());
        assertEquals(0, game1.getAdvantageCount());

        game1.serverWin(); // server advantage
        assertEquals(server, game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());
        assertNull(game1.getWinner());

        game1.serverWin(); // server win
        assertEquals(server, game1.getWinner());
        
    }

    @Test
    void testServerLoseWinOneAd() {
        server = game1.getServer();
        receiver = game1.getReceiver();

        game1.serverWin(); // 15-0
        game1.serverWin(); // 30-0
        game1.serverWin(); // 40-0
        game1.receiverWin(); // 40-15
        game1.receiverWin(); // 40-30    
        game1.receiverWin(); // 40-40
        assertNull(game1.getAdvantage());
        assertEquals(0, game1.getAdvantageCount());

        game1.serverWin(); // server advantage
        assertEquals(server, game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());
        assertNull(game1.getWinner());

        game1.receiverWin(); // 40-40, no advantage
        assertNull(game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());
        assertNull(game1.getWinner());
    

        game1.serverWin(); // server win
        assertEquals(server, game1.getWinner());

    }

    @Test
    void testReceiverWinsOneAd() {
        server = game1.getServer();
        receiver = game1.getReceiver();

        game1.serverWin(); // 15-0
        game1.serverWin(); // 30-0
        game1.serverWin(); // 40-0
        game1.receiverWin(); // 40-15
        game1.receiverWin(); // 40-30    
        game1.receiverWin(); // 40-40
        assertNull(game1.getAdvantage());
        assertEquals(0, game1.getAdvantageCount());

        game1.receiverWin(); // server advantage
        assertEquals(receiver, game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());

        game1.receiverWin(); // server win
        assertEquals(receiver, game1.getWinner());

    }

    @Test
    void testReceiverLoseWinOneAd() {
        server = game1.getServer();
        receiver = game1.getReceiver();

        game1.serverWin(); // 15-0
        game1.serverWin(); // 30-0
        game1.serverWin(); // 40-0
        game1.receiverWin(); // 40-15
        game1.receiverWin(); // 40-30    
        game1.receiverWin(); // 40-40
        assertNull(game1.getAdvantage());
        assertEquals(0, game1.getAdvantageCount());

        game1.serverWin(); // server advantage
        assertEquals(server, game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());
        assertNull(game1.getWinner());

        game1.receiverWin(); // 40-40, no advantage
        assertNull(game1.getAdvantage());
        assertEquals(1, game1.getAdvantageCount());
        assertNull(game1.getWinner());
    

        game1.receiverWin(); // receiver win
        assertEquals(receiver, game1.getWinner());
    }

    @Test
    void testServerWinsMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // server win
        assertEquals(server, game2.getWinner());
    }

    @Test
    void testReceiverWinsMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver advantage
        assertEquals(receiver, game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver win
        assertEquals(receiver, game2.getWinner());
        
    }

    @Test
    void testServerWinsBeforeMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // server win
        assertEquals(server, game2.getWinner());

    }

    @Test
    void testReceiverWinsBeforeMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.receiverWin(); // receiver advantage
        assertEquals(receiver, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver win
        assertEquals(receiver, game2.getWinner());
    }

    @Test
    void testServerWinsAfterMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver advantage
        assertEquals(receiver, game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // server win
        assertEquals(server, game2.getWinner());
    }

    @Test
    void testReceiverWinsAfterMaxAd() {
        server = game2.getServer();
        receiver = game2.getReceiver();

        game2.serverWin(); // 15-0
        game2.serverWin(); // 30-0
        game2.serverWin(); // 40-0
        game2.receiverWin(); // 40-15
        game2.receiverWin(); // 40-30    
        game2.receiverWin(); // 40-40
        assertNull(game2.getAdvantage());
        assertEquals(0, game2.getAdvantageCount());

        game2.serverWin(); // server advantage
        assertEquals(server, game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(1, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver advantage
        assertEquals(receiver, game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.serverWin(); // 40-40, no advantage
        assertNull(game2.getAdvantage());
        assertEquals(2, game2.getAdvantageCount());
        assertNull(game2.getWinner());

        game2.receiverWin(); // receiver win
        assertEquals(receiver, game2.getWinner());
    }

    @Test
    void testResetToNewGame() {
        game0.receiverWin();
        game0.receiverWin();
        game0.receiverWin();
        game0.receiverWin();

        game0.resetToNewGame();
        assertEquals(2, game0.getGameNumber());
        assertEquals("Ferguson", game0.getServer().getName());
        assertEquals(GamePosition.SERVING, game0.getServer().getPosition());
        assertEquals(0, game0.getServerPoints());
        assertEquals("Chalamet", game0.getReceiver().getName());
        assertEquals(GamePosition.RECEIVING, game0.getReceiver().getPosition());

        assertEquals(0, game0.getReceiverPoints());
        assertEquals(0, game0.getAdvantageCount());
        assertNull(game0.getWinner());
        assertNull(game0.getAdvantage());
    }

    // @Test
    // void testGetPlayerPoints() {

    // }
 }
