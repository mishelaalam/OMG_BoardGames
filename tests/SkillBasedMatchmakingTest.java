import matchmaking.CheckersSkillBasedMatchmaking;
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


}
