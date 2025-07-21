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
            Matches ms = reader.read();
            ArrayList<Match> matches = ms.getMatches();
            checkMatch(matches.get(0), "Chalamet", "Ferguson", "singles");
            checkMatch(matches.get(1), "Aaron", "Alvin", "singles");

            checkMatchFull(matches.get(0), "Chalamet","Ferguson","singles", 0,
                             0, 0, 0, false);
            checkMatchFull(matches.get(1), "Aaron","Alvin","singles", 0,
                             0, 0, 0, false);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }




}