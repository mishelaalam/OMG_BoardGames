package matchmaking;

import java.util.ArrayList;
import java.util.Queue;
import utilities.User;

public class CheckersSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected CheckersSkillBasedMatchmaking(Queue<User> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches, GameType.CHECKERS);
    }

    @Override
    public long getDifference(User playerOne, User playerTwo) {
        return playerOne.getCheckersRanking().rankDifference(playerTwo.getCheckersRanking());
    }
}
