package persistence;

import model.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads matches from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads matches from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Matches read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseMatches(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses matches from JSON object and returns it
    private Matches parseMatches(JSONObject jsonObject) {
        Matches ms = new Matches();
        // addMatches(ms, jsonObject);
        return ms;
    }

    // MODIFIES: ms
    // EFFECTS: parses thingies from JSON object and adds them to matches
    private void addMatches(Matches ms, JSONObject jsonObject) {
        // JSONArray jsonArray = jsonObject.getJSONArray("thingies");
        // for (Object json : jsonArray) {
        //     JSONObject nextThingy = (JSONObject) json;
        //     addThingy(ms, nextThingy);
        // }
    }

    // MODIFIES: ms
    // EFFECTS: parses thingy from JSON object and adds it to matches
    private void addMatch(Matches ms, JSONObject jsonObject) {
        // String name = jsonObject.getString("name");
        // Category category = Category.valueOf(jsonObject.getString("category"));
        // Thingy thingy = new Thingy(name, category);
        // ms.addThingy(thingy);
    }
}
