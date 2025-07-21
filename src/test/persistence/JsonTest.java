package persistence;

import model.Match;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkMatch(Match match, String player1, String player2, String matchType) {
        assertEquals(player1, match.getPlayer1());
        assertEquals(player2, match.getPlayer2());
        assertEquals(matchType, match.getMatchType());

    }

    protected void checkMatchFull(Match match, String player1, String player2, String matchType,
                                  int games, int maxAds, int p1GameScore, int p2GameScore, boolean fs) {
        assertEquals(player1, match.getPlayer1());
        assertEquals(player2, match.getPlayer2());
        assertEquals(matchType, match.getMatchType());

        assertEquals(games, match.getGames());
        assertEquals(maxAds, match.getMaxAdvantages());
        assertEquals(p1GameScore, match.getP1GameScore());
        assertEquals(p2GameScore, match.getP2GameScore());
        assertEquals(fs, match.getFinishedStatus());

    }
}
