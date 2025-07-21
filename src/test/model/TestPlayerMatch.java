package model;

// import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;


public class TestPlayerMatch {
    PlayerMatch player;

    @BeforeEach
    void setup() {
        player = new PlayerMatch("Chalamet");
    }

    @Test
    void constructorTest() {
        assertEquals("Chalamet", player.getName());
        assertEquals(0, player.getScore());
    }

    @Test
    void addScoreTest() {
        player.addScore();
        assertEquals(1, player.getScore());

        player.addScore();
        assertEquals(2, player.getScore());
    }
}
