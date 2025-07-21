package persistence;

import model.Match;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkMatch(Match match, String player1, String player2, String matchType) {
        assertEquals(player1, match.getPlayer1());
        assertEquals(player2, match.getPlayer2());
        assertEquals(matchType, match.getMatchType());

    }
}
