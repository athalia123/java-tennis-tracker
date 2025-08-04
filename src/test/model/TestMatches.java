package model;

//import static org.junit.jupiter.api.Assertions.assertTrue;
// import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestMatches {
     private Matches matches;

    @BeforeEach
    void runBefore() {
        matches = new Matches();
        // match = new Match("Chalamet", "Ferguson", "singles");
    }

    @Test
    void constructorTest() {
        assertEquals(0, matches.getMatches().size());
    }

    @Test
    void testAddNewMatch() {
        matches.addNewMatch("Chalamet", "Ferguson", "singles");
        assertEquals(1, matches.getMatches().size());

    }

    @Test
    void testRemoveMatch() {
        matches.addNewMatch("Chalamet", "Ferguson", "singles");
        assertEquals(1, matches.getMatches().size());
        matches.removeMatch(0);
        assertEquals(0, matches.getMatches().size());
    }
}
