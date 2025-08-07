package model;

import java.util.Map;

import org.junit.jupiter.api.Test;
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
        testStats.addServeStats(true, Statistics.SERVE_1ST_IN, true);
        assertEquals(1, testStats.getAces());
        assertEquals(1, testStats.getServe1stIn());
        assertEquals(1, testStats.getServe1stInWon());
        
        testStats.addServeStats(false, Statistics.SERVE_1ST_IN, false);
        assertEquals(2, testStats.getServe1stIn());
        assertEquals(1, testStats.getServe1stInWon());

        testStats.addServeStats(false, Statistics.DOUBLE_FAULT, false);
        assertEquals(1, testStats.getDoubleFaults());

        testStats.addServeStats(false, Statistics.SERVE_2ND_IN, false);
        assertEquals(1, testStats.getServe2ndIn());

        testStats.addServeStats(false, Statistics.SERVE_2ND_IN, true);
        assertEquals(2, testStats.getServe2ndIn());
        assertEquals(1, testStats.getServe2ndInWon());
    }

    @Test
    void testGenerateStats() {
        testStats.addServeStats(true, Statistics.SERVE_1ST_IN, true);        
        testStats.addServeStats(false, Statistics.SERVE_1ST_IN, false);
        testStats.addServeStats(false, Statistics.DOUBLE_FAULT, false);
        testStats.addServeStats(false, Statistics.SERVE_2ND_IN, false);
        testStats.addServeStats(false, Statistics.SERVE_2ND_IN, true);
        testStats.addServeStats(false, Statistics.SERVE_2ND_IN, false);
        testStats.addServeStats(false, Statistics.DOUBLE_FAULT, false);

        statMap = testStats.generateStats();
        assertEquals((Integer) 1, (Integer) statMap.get(Statistics.ACE));
        assertEquals((Integer) 50, (Integer) statMap.get(Statistics.SERVE_1ST_WON));
        assertEquals((Integer) 33, (Integer) statMap.get(Statistics.SERVE_2ND_WON));
        assertEquals((Integer) 2, (Integer) statMap.get(Statistics.DOUBLE_FAULT));
        
    }
}
