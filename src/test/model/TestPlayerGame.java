package model;

import static org.junit.Assert.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

public class TestPlayerGame {
    private PlayerGame p1;

    @BeforeEach
    void runBefore() {
        p1 = new PlayerGame("chalamet", GamePosition.SERVING);
    }

    @Test
    void constructorTest() {
        assertEquals("chalamet", p1.getName());
        assertEquals(GamePosition.SERVING, p1.getPosition());
        assertEquals(0, p1.getPoints());
        assertFalse(p1.getWon());
    }
    
    @Test
    void setWinnerTest() {
        p1.setWinner();
        assertTrue(p1.getWon());
    }

    @Test
    void changePositionTest() {
        PlayerGame p2 = new PlayerGame("ferguson", GamePosition.RECEIVING);

        p1.changePosition();
        assertEquals(GamePosition.RECEIVING, p1.getPosition());
        p2.changePosition();
        assertEquals(GamePosition.SERVING, p2.getPosition());
    }
}

