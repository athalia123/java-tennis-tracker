package persistence;

import model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
    JsonWriter writer;
    Matches ms;

    @BeforeEach
    void setup() {
        ms = new Matches();
    }

    @Test
    void testWriterInvalidFile() {
        try {
            writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyMatches() {
        try {
            writer = new JsonWriter("./data/testWriterEmptyMatches.json");
            writer.open();
            writer.write(ms);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyMatches.json");
            ms = reader.read();
            assertEquals(0, ms.getMatches().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralMatches() {
        try {
            ms.addNewMatch("Chalamet", "Ferguson", "singles");
            ms.addNewMatch("Aaron", "Alvin", "singles");
            
            writer = new JsonWriter("./data/testWriterGeneralMatches.json");
            writer.open();
            writer.write(ms);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralMatches.json");
            PlayerMatch p1 = new PlayerMatch("Chalamet");
            PlayerMatch p2 = new PlayerMatch("Ferguson");
            PlayerMatch p3 = new PlayerMatch("Aaron");
            PlayerMatch p4 = new PlayerMatch("Alvin");

            ms = reader.read();
            ArrayList<Match> matches = ms.getMatches();
            assertEquals(2, matches.size());
            checkMatch(matches.get(0), p1, p2, "singles");
            checkMatch(matches.get(1), p3, p4, "singles");

            checkMatchFull(matches.get(0), p1, p2, "singles", 0,
                             0,  false);
            checkMatchFull(matches.get(1), p3, p4, "singles", 0,
                             0,  false);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testSaveMatches() {
        try {
            ms.addNewMatch("Chalamet", "Ferguson", "singles");
            ms.addNewMatch("Aaron", "Alvin", "singles");
            
            writer = new JsonWriter("./data/testWriterGeneralMatches.json");
            writer.saveMatches(ms);

            JsonReader reader = new JsonReader("./data/testWriterGeneralMatches.json");
            PlayerMatch p1 = new PlayerMatch("Chalamet");
            PlayerMatch p2 = new PlayerMatch("Ferguson");
            PlayerMatch p3 = new PlayerMatch("Aaron");
            PlayerMatch p4 = new PlayerMatch("Alvin");

            ms = reader.read();
            ArrayList<Match> matches = ms.getMatches();
            assertEquals(2, matches.size());
            checkMatch(matches.get(0), p1, p2, "singles");
            checkMatch(matches.get(1), p3, p4, "singles");

            checkMatchFull(matches.get(0), p1, p2, "singles", 0,
                             0,  false);
            checkMatchFull(matches.get(1), p3, p4, "singles", 0,
                             0,  false);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }




}