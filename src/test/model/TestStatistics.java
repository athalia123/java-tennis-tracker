package model;

import java.util.Map;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertEquals;

import java.util.HashMap;

public class TestStatistics {
    private Statistics testStats;
    private Map<String, Integer> statMap;

    @BeforeEach
    void runBefore() {
        testStats = new Statistics();
        statMap = new HashMap<>();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testStats.getAces());
        assertEquals(0, testStats.getDoubleFaults());
        assertEquals(0, testStats.getServe1stIn());
        assertEquals(0, testStats.getServe1stInWon());
        assertEquals(0, testStats.getServe2ndIn());
        assertEquals(0, testStats.getServe2ndInWon());
    }

    @Test
    void testAddServeStats() {
        
    }
}
