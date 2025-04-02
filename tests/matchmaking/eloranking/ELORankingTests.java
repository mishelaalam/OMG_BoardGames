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

    @Test
    public void connectFourLossTest() {
        User john = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        john.getConnectFourRanking().setRank(1400);
        rick.getConnectFourRanking().setRank(1200);
        rick.getConnectFourRanking().playerLose(john.getConnectFourRanking());
        assertEquals(1405, john.getConnectFourRanking().getRank());
        assertEquals(1195, rick.getConnectFourRanking().getRank());
    }

    @Test
    public void ticTacToeTieTest() {
        User john = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        john.getTicTacToeRanking().setRank(1502);
        rick.getTicTacToeRanking().setRank(1151);
        john.getTicTacToeRanking().playerTie(rick.getTicTacToeRanking());
        assertEquals(1496, john.getTicTacToeRanking().getRank());
        assertEquals(1157, rick.getTicTacToeRanking().getRank());
    }

    @Test
    public void connectFourZeroedOutRanking() {
        User john = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        john.getTicTacToeRanking().setRank(300);
        rick.getTicTacToeRanking().setRank(0);
        john.getTicTacToeRanking().playerWin(rick.getTicTacToeRanking());
        assertEquals(302, john.getTicTacToeRanking().getRank());
        assertEquals(0, rick.getTicTacToeRanking().getRank());
    }
}
