package persistence;

import model.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkMatch(Match match, PlayerMatch player1, PlayerMatch player2, String matchType) {
        assertEquals(player1.getName(), match.getPlayer1());
        assertEquals(player2.getName(), match.getPlayer2());
        assertEquals(matchType, match.getMatchType());

    }

    protected void checkMatchFull(Match match, PlayerMatch player1, PlayerMatch player2, String matchType,
                                  int games, int maxAds, boolean fs) {
        assertEquals(player1.getName(), match.getPlayer1());
        assertEquals(player2.getName(), match.getPlayer2());
        assertEquals(matchType, match.getMatchType());

        assertEquals(games, match.getGames());
        assertEquals(maxAds, match.getMaxAdvantages());
        assertEquals(player1.getScore(), match.getP1GameScore());
        assertEquals(player2.getScore(), match.getP2GameScore());
        assertEquals(fs, match.getFinishedStatus());

    }
}
