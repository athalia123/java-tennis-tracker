package persistence;

import model.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {
    JsonReader reader;

    @Test
    void testReaderNonExistentFile() {
        reader = new JsonReader("./data/noSuchFile.json");
        try {
            Matches ms = reader.read();
            fail("IOException expected"); 
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyMatches() {
        reader = new JsonReader("./data/testReaderEmptyMatches.json");
        try {
            Matches ms = reader.read();
            assertEquals(0, ms.getMatches().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralMatches() {
        reader = new JsonReader("./data/testReaderGeneralMatches.json");
        try {

            PlayerMatch p1 = new PlayerMatch("Chalamet");
            PlayerMatch p2 = new PlayerMatch("Ferguson");
            PlayerMatch p3 = new PlayerMatch("Aaron");
            PlayerMatch p4 = new PlayerMatch("Alvin");

            Matches ms = reader.read();
            ArrayList<Match> matches = ms.getMatches();
            assertEquals(2, matches.size());
            checkMatch(matches.get(0), p1, p2, "singles");
            checkMatch(matches.get(1), p3, p4, "singles");

            checkMatchFull(matches.get(0), p1, p2, "singles", 0,
                             0,  false);
            checkMatchFull(matches.get(1), p3, p4, "singles", 0,
                             0,  false);
    
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }




}