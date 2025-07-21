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
            ms = reader.read();
            ArrayList<Match> matches = ms.getMatches();
            assertEquals(2, matches.size());
            checkMatch(matches.get(0), "Chalamet", "Ferguson", "singles");
            checkMatch(matches.get(1), "Aaron", "Alvin", "singles");

            checkMatchFull(matches.get(0), "Chalamet","Ferguson","singles", 0,
                             0, 0, 0, false);
            checkMatchFull(matches.get(1), "Aaron","Alvin","singles", 0,
                             0, 0, 0, false);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }




}