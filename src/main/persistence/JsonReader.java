package persistence;

import model.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;
import java.util.Map;
import java.util.HashMap;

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

        PlayerMatch p1 = newPlayerMatch(jsonObject.getJSONObject("player1"));
        PlayerMatch p2 = newPlayerMatch(jsonObject.getJSONObject("player2"));

        String mt = jsonObject.getString("matchType");
        int games = jsonObject.getInt("games");
        int maxAdvantages = jsonObject.getInt("maxAdvantages");
        boolean finishedStatus = jsonObject.getBoolean("finishedStatus");
        Game gameInstance;
        try {
            gameInstance = newGameInstance(jsonObject.getJSONObject("gameInstance"));
        } catch (JSONException je) {
            // do nothing
            gameInstance = null;
            System.out.println("game instance is null");
        }

        
        Match match = new Match(p1, p2, mt, games, maxAdvantages, finishedStatus, gameInstance);
        ms.addNewMatch(match);
    }

    // EFFECT: parses PlayerMatch information from JSON Object, returns the PlayerMatch
    private PlayerMatch newPlayerMatch(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int score = jsonObject.getInt("score");
        // TODO: undo for stats persistence
        Statistics stats = newStatistics(jsonObject.getJSONObject("statistics"));

        return new PlayerMatch(name, score, stats);
        
    }

    // EFFECT: parses Game information from JSON Object, returns the Game
    private Game newGameInstance(JSONObject jsonObject) {
        System.out.println("game instance found");
        Map<String, Object> paramsMap = new HashMap<>();

        paramsMap.put("gameNumber", jsonObject.getInt("gameNumber"));
        paramsMap.put("maxAds", jsonObject.getInt("maxAdvantages"));
        paramsMap.put("adCount", jsonObject.getInt("advantageCount"));
        

        try {
            String gamePos = jsonObject.getString("advantage");
            paramsMap.put("advantage", stringToGamePosition(gamePos));
        } catch (JSONException je) {
            // do nothing
        }

        try {
            String gamePos = jsonObject.getString("winner");
            paramsMap.put("winner", stringToGamePosition(gamePos));
        } catch (JSONException je) {
            // do nothing
        }

        paramsMap.put("server", newPlayerGame(jsonObject.getJSONObject("server")));
        paramsMap.put("receiver", newPlayerGame(jsonObject.getJSONObject("receiver")));
        
        return new Game(paramsMap);
    }

    // EFFECT: return a GamePosition object for the given string
    private GamePosition stringToGamePosition(String gamePos) {
        if (gamePos.equals("SERVING")) {
            return GamePosition.SERVING;
        } else {
            return GamePosition.RECEIVING;
        }
    }

    // EFFECT: parses Game information from JSON Object, returns the PlayerGame
    private PlayerGame newPlayerGame(JSONObject jsonObject) {
        System.out.println("player game found");
        Map<String, Object> paramsMap = new HashMap<>();

        paramsMap.put("name", jsonObject.getString("name"));
        paramsMap.put("position", stringToGamePosition(jsonObject.getString("position")));
        paramsMap.put("points", jsonObject.getInt("points"));
        paramsMap.put("won", jsonObject.getBoolean("won"));

        return new PlayerGame(paramsMap);
    }

    // EFFECT: parses Statistics information from JSON Object, returnse the Statsitcs
    private Statistics newStatistics(JSONObject jsonObject) {
        System.out.println("statistics found");
        Map<String, Integer> paramsMap = new HashMap<>();

        addStatParam(paramsMap, Statistics.ACE, jsonObject);
        addStatParam(paramsMap, Statistics.DOUBLE_FAULT, jsonObject);
        addStatParam(paramsMap, Statistics.SERVE_1ST_IN, jsonObject);
        addStatParam(paramsMap, Statistics.SERVE_1ST_WON, jsonObject);
        addStatParam(paramsMap, Statistics.SERVE_2ND_IN, jsonObject);
        addStatParam(paramsMap, Statistics.SERVE_2ND_WON, jsonObject);

        return new Statistics(paramsMap);
    }

    // EFFECT: adds a key value pair with given key from json object to the map
    private void addStatParam(Map<String, Integer> map, String key, JSONObject jsonObject) {
        map.put(key, jsonObject.getInt(key));
    }
}
