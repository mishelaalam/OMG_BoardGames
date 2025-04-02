package matchmaking.eloranking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.User;

import java.util.ArrayList;

public class ELORankingTests {
    @Test
    public void checkersWinTest() {
        User john = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        rick.getCheckersRanking().setRank(1052);
        john.getCheckersRanking().playerWin(rick.getCheckersRanking());
        assertEquals(1018, john.getCheckersRanking().getRank());
        assertEquals(1034, rick.getCheckersRanking().getRank());
    }
}
