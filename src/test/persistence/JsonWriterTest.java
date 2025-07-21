package persistence;

import model.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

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
    void testWriterEmptyWorkroom() {
        try {
            writer = new JsonWriter("./data/testWriterEmptyMatches.json");
            writer.open();
            writer.write(ms);
            writer.close();

            // JsonReader reader = new JsonReader("./data/testWriterEmptyWorkroom.json");
            // wr = reader.read();
            // assertEquals("My work room", wr.getName());
            // assertEquals(0, wr.numThingies());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            ms.addNewMatch("Chalamet", "Ferguson", "singles");
            ms.addNewMatch("Aaron", "Alving", "singles");
            
            writer = new JsonWriter("./data/testWriterGeneralWorkroom.json");
            writer.open();
            writer.write(ms);
            writer.close();

            // JsonReader reader = new JsonReader("./data/testWriterGeneralWorkroom.json");
            // wr = reader.read();
            // assertEquals("My work room", wr.getName());
            // List<Thingy> thingies = wr.getThingies();
            // assertEquals(2, thingies.size());
            // checkThingy("saw", Category.METALWORK, thingies.get(0));
            // checkThingy("needle", Category.STITCHING, thingies.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }




}