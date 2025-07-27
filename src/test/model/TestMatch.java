package model;

// import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TestMatch {
    private Match match;

    @BeforeEach
    void runBefore() {
        match = new Match("Chalamet", "Ferguson", "singles");
    }

    @Test
    void matchTest() {
        assertEquals("Chalamet", match.getPlayer1());
        assertEquals("Ferguson", match.getPlayer2());
        assertEquals("singles", match.getMatchType());
        assertEquals(0, match.getP1GameScore());
        assertEquals(0, match.getP2GameScore());
        assertFalse(match.getFinishedStatus());

    }

    @Test
    void setMaxAdvantagesTest() {
        match.setMaxAdvantages(0);
        assertEquals(0, match.getMaxAdvantages());
    match.setMaxAdvantages(1);
        assertEquals(1, match.getMaxAdvantages());
    }

    @Test
    void setGamesTest() {
        match.setGames(1);
        assertEquals(1, match.getGames());
        match.setGames(3);
        assertEquals(3, match.getGames());
    }

    @Test
    void newGameTest() {
        match.newGame(1);
        assertEquals("Chalamet", match.getGameInstance().getServer().getName());
        assertEquals("Ferguson", match.getGameInstance().getReceiver().getName());

        match.newGame(2);
        assertEquals("Ferguson", match.getGameInstance().getServer().getName());
        assertEquals("Chalamet", match.getGameInstance().getReceiver().getName());
    }

    @Test
    void checkFinishedFalseTest() {

    }
    
    @Test
    void checkFinishedTrueTest() {

    }

    @Test
    void updateGameScoreTest() {
        
    }

}