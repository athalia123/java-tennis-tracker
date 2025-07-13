package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    private Boolean checkMatch(String mt) {
        return mt == "singles" || mt == "doubles";
    }
}
