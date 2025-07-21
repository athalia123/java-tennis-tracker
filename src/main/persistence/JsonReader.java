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
        addMatches(ms, jsonObject);
        return ms;
    }

    // MODIFIES: ms
    // EFFECTS: parses each match from JSON object and adds them to matches
    private void addMatches(Matches ms, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("matches");
        for (Object json : jsonArray) {
            JSONObject nextMatch = (JSONObject) json;
            addMatch(ms, nextMatch);
        }
    }

    // MODIFIES: ms
    // EFFECTS: parses match from JSON object and adds it to matches
    private void addMatch(Matches ms, JSONObject jsonObject) {
        JSONObject p1 = jsonObject.getJSONObject("player1");
        JSONObject p2 = jsonObject.getJSONObject("player2");
        String mt = jsonObject.getString("matchType");
        String p1Name = p1.getString("name");
        String p2Name = p2.getString("name");

        ms.addNewMatch(p1Name, p2Name, mt);
    }

}
