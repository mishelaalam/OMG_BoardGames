package matchmaking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.User;

import java.util.ArrayList;

public class MatchTests {
    @Test
    public void checkIfMatchIsFullTest() {
        Match match = new Match(null, null, false, GameType.CHECKERS);
        User kyle = new User("kyle", "kyle@gmail.com", "password123",
                "kyleProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        match.setPlayerOne(kyle);
        assertFalse(match.isMatchFull());
        match.setPlayerTwo(rick);
        assertTrue(match.isMatchFull());
    }
}
