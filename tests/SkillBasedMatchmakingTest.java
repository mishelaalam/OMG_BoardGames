import matchmaking.CheckersSkillBasedMatchmaking;
import matchmaking.ConnectFourSkillBasedMatchmaking;
import matchmaking.TicTacToeSkillBasedMatchmaking;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.User;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class SkillBasedMatchmakingTest {
    @Test
    public void testCheckersMatchFound() {
        User john = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        rick.getCheckersRanking().setRank(1052);
        CheckersSkillBasedMatchmaking checkersSkillBasedMatchmaking = new CheckersSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        checkersSkillBasedMatchmaking.addPlayer(john);
        checkersSkillBasedMatchmaking.addPlayer(rick);
        checkersSkillBasedMatchmaking.findMatch(checkersSkillBasedMatchmaking.getPlayerQueue().poll(), 100);

        assertTrue(checkersSkillBasedMatchmaking.findMatch(checkersSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
    }

    @Test
    public void testCheckersRankingsTooFarApart() {
        User john2 = new User("john", "john@gmail.com", "password123",
                "johnProfile", "server", 404, new ArrayList<>(), null);
        User rick2 = new User("rick", "rickroll@gmail.com", "nevergonnagiveyouup",
                "rickProfile", "server2", 242, new ArrayList<>(), null);
        rick2.getCheckersRanking().setRank(1200);
        CheckersSkillBasedMatchmaking checkersSkillBasedMatchmaking = new CheckersSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        checkersSkillBasedMatchmaking.addPlayer(john2);
        checkersSkillBasedMatchmaking.addPlayer(rick2);
        checkersSkillBasedMatchmaking.findMatch(checkersSkillBasedMatchmaking.getPlayerQueue().poll(), 100);
        assertFalse(checkersSkillBasedMatchmaking.findMatch(checkersSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
    }

    @Test
    public void testConnectFourMatchFound() {
        User johnson = new User("johnson", "johnson@gmail.com", "password123",
                "johnsonProfile", "server", 404, new ArrayList<>(), null);
        User ricky = new User("ricky", "rickyroll@gmail.com", "nevergonnagiveyouup",
                "rickyProfile", "server2", 242, new ArrayList<>(), null);
        User mark = new User("mark", "mark@gmail.com", "kayfabe", "markProfile",
                "169.254.0.0", 153, new ArrayList<>(), null);
        mark.getConnectFourRanking().setRank(1010);
        johnson.getConnectFourRanking().setRank(1200);
        ConnectFourSkillBasedMatchmaking connectFourSkillBasedMatchmaking = new ConnectFourSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        connectFourSkillBasedMatchmaking.addPlayer(johnson);
        connectFourSkillBasedMatchmaking.addPlayer(ricky);
        connectFourSkillBasedMatchmaking.addPlayer(mark);
        assertFalse(connectFourSkillBasedMatchmaking.findMatch(connectFourSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        assertFalse(connectFourSkillBasedMatchmaking.findMatch(connectFourSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        assertTrue(connectFourSkillBasedMatchmaking.findMatch(connectFourSkillBasedMatchmaking.getPlayerQueue().poll(), 100));

    }

    @Test
    public void testTicTacToeSearchAgain() {
        User kyle = new User("kyle", "kyle@gmail.com", "password123",
                "kyleProfile", "server", 404, new ArrayList<>(), null);
        User marky = new User("mark", "mark@gmail.com", "kayfabe", "markProfile",
                "169.254.0.0", 153, new ArrayList<>(), null);
        marky.getTicTacToeRanking().setRank(1180);
        TicTacToeSkillBasedMatchmaking ticTacToeSkillBasedMatchmaking = new TicTacToeSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        ticTacToeSkillBasedMatchmaking.addPlayer(marky);
        ticTacToeSkillBasedMatchmaking.addPlayer(kyle);
        assertFalse(ticTacToeSkillBasedMatchmaking.findMatch(ticTacToeSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        assertFalse(ticTacToeSkillBasedMatchmaking.findMatch(ticTacToeSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        ticTacToeSkillBasedMatchmaking.searchAgainBaseCase(kyle);
        assertEquals(0, ticTacToeSkillBasedMatchmaking.getFindingOpponentMatches().size());
    }

    @Test
    public void unsuccessfulSearchAgain() {
        User kyler = new User("kyle", "kyle@gmail.com", "password123",
                "kyleProfile", "server", 404, new ArrayList<>(), null);
        User markstrom = new User("mark", "mark@gmail.com", "kayfabe", "markProfile",
                "169.254.0.0", 153, new ArrayList<>(), null);
        markstrom.getTicTacToeRanking().setRank(1680);
        TicTacToeSkillBasedMatchmaking ticTacToeSkillBasedMatchmaking = new TicTacToeSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        ticTacToeSkillBasedMatchmaking.addPlayer(markstrom);
        ticTacToeSkillBasedMatchmaking.addPlayer(kyler);
        assertFalse(ticTacToeSkillBasedMatchmaking.findMatch(ticTacToeSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        assertFalse(ticTacToeSkillBasedMatchmaking.findMatch(ticTacToeSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        ticTacToeSkillBasedMatchmaking.searchAgainBaseCase(kyler);
        assertEquals(2, ticTacToeSkillBasedMatchmaking.getFindingOpponentMatches().size());
    }

    @Test
    public void testRemovalOfEmptyMatches() {
        TicTacToeSkillBasedMatchmaking ticTacToeSkillBasedMatchmaking = new TicTacToeSkillBasedMatchmaking(new LinkedList<>(), new ArrayList<>());
        ticTacToeSkillBasedMatchmaking.addPlayer(null);
        assertFalse(ticTacToeSkillBasedMatchmaking.findMatch(ticTacToeSkillBasedMatchmaking.getPlayerQueue().poll(), 100));
        ticTacToeSkillBasedMatchmaking.removeMatchesWithNoPlayers();
        assertEquals(0, ticTacToeSkillBasedMatchmaking.getFindingOpponentMatches().size());
    }
}
