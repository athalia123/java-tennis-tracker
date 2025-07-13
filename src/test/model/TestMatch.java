package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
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
        assertTrue(checkMatch(match.getMatchType()));
    }

    @Test
    void setMaxAdvantagesTest() {
        match.setMaxAdvantages(0);
        assertTrue(match.getMaxAdvantages() >= 0);
    }

    @Test
    void setGames() {
        match.setGames(1);
        assertTrue(match.getGames() > 0);
        assertEquals(1, match.getGames());
        match.setGames(3);
        assertEquals(3, match.getGames());
    }


    private Boolean checkMatch(String mt) {
        return mt == "singles" || mt == "doubles";
    }
}
