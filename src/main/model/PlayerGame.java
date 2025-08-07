package model;

import org.json.JSONObject;
import java.util.Map;

import persistence.Writable;

// import org.json.JSONObject;

// import persistence.*;

// Represents player information required at the game level
public class PlayerGame implements Writable {
    private String name;
    private GamePosition position;
    private int points;
    private boolean won;

    // EFFECT: initializes a new player in a game with given name, position and zero points
    public PlayerGame(String name, GamePosition p) {
        this.name = name;
        points = 0;
        position = p;
        won = false;
    }


    // MODIFIES: this
    // EFFECT: player won, set won as true
    public void setWinner() {
        won = true;
    }

    // MODIFIES: this
    // EFFECT: changes position from serving to receiving, or receiving to serving
    public void changePosition() {
        if (position == GamePosition.SERVING) {
            position = GamePosition.RECEIVING;
        } else {
            position = GamePosition.SERVING;
        }

    }

    // MODIFIES: this
    // EFFECT: reset all the fields to values when PlayerGame is initialized, and change position
    public void reset() {
        changePosition();
        points = 0;
        won = false;
    }

    // setters
    public void setPoints(int points) {
        this.points = points;
    }


    // getters
    public String getName() {
        return name;
    }

    public GamePosition getPosition() {
        return position;
    }

    public int getPoints() {
        return points;
    }

    public boolean getWon() {
        return won;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        json.put("name", name);
        json.put("position", position.toString());
        json.put("points", points);
        json.put("won", won);

        return json;
    }

    // EFFECT: initializes a new player in a game with given fields passed through paramsMap
    public PlayerGame(Map<String, Object> paramsMap) {
        name = (String) paramsMap.get("name");
        position = (GamePosition) paramsMap.get("position");
        points = (Integer) paramsMap.get("points");
        won = (Boolean) paramsMap.get("won");
    }
}
