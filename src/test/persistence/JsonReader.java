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

//     @Test
//     void testReaderEmptyMatches() {
//         reader = new JsonReader("./data/testReaderEmptyMatches.json");
//         try {
//             Matches ms = reader.read();
//             // assertEquals(0, ms.numThingies());
//         } catch (IOException e) {
//             fail("Couldn't read from file");
//         }
//     }

//     @Test
//     void testReaderGeneralMatches() {
//         reader = new JsonReader("./data/testReaderGeneralMatches.json");
//         try {
//             Matches ms = reader.read();

//             ArrayList<Match> match = ms.getMatches();
            
//             // use checkMatch here
//         } catch (IOException e) {
//             fail("Couldn't read from file");
//         }
//     }
// }