import networking.*;
import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {
    private Database database;
    private final String PLAYER1 = "player1";
    private final String PLAYER2 = "player2";
    private final String GAME_TYPE = "connect4"; //this will be enum (changed by matchmaking)

    @BeforeEach
    void init() {
        database = new Database();
    }

    @Test
    void updatePlayerRecordsWinLoseTest() {
        database.updatePlayerRecords(PLAYER1, PLAYER2, PLAYER1);
        Database.PlayerRecord p1 = database.getPlayerRecord(PLAYER1);
        Database.PlayerRecord p2 = database.getPlayerRecord(PLAYER2);

        assertAll(
                () -> assertEquals(1, p1.wins),
                () -> assertEquals(1, p2.losses),
                () -> assertEquals(0, p1.losses),
                () -> assertEquals(0, p2.wins)
        );
    }

    @Test
    void updatePlayerRecordsTieTest() {
        database.updatePlayerRecords(PLAYER1, PLAYER2, null);
        Database.PlayerRecord p1 = database.getPlayerRecord(PLAYER1);
        Database.PlayerRecord p2 = database.getPlayerRecord(PLAYER2);

        assertAll(
                () -> assertEquals(1, p1.ties),
                () -> assertEquals(1, p2.ties),
                () -> assertEquals(0, p1.wins),
                () -> assertEquals(0, p2.wins)
        );
    }

    @Test
    void updateLeaderboardStoreMatchHistoryTest() {
        database.updateLeaderboard(GAME_TYPE, PLAYER1, PLAYER2, false);
        List<Database.MatchResult> history = database.matchHistory.get(GAME_TYPE);
        Database.MatchResult result = history.getFirst();

        assertAll(
                () -> assertNotNull(history),
                () -> assertEquals(1, history.size()),
                () -> assertTrue(result.winnerId.equals(PLAYER1) || result.winnerId.equals(PLAYER2))
        );
    }

    @Test
    void getTopPlayersNewGameTest() {
        List<String> topPlayers = database.getTopPlayers("newGame");
        assertTrue(topPlayers.isEmpty()); //top players for a new game type should be empty
    }

    // for leaderboard sorting, test will be on matchmaking
}