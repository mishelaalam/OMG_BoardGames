package matchmaking;

import java.util.ArrayList;
import java.util.Queue;
import utilities.User;

public class ConnectFourSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected ConnectFourSkillBasedMatchmaking(Queue<User> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches, GameType.CONNECT_FOUR);
    }

    @Override
    public long getDifference(User playerOne, User playerTwo) {
        return playerOne.getConnectFourRanking().rankDifference(playerTwo.getConnectFourRanking());
    }
}
