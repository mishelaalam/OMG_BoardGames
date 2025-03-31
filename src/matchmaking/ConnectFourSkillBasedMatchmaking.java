package matchmaking;

import java.util.ArrayList;
import java.util.Queue;

public class ConnectFourSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected ConnectFourSkillBasedMatchmaking(Queue<TemporaryPlayerClass> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches);
    }

    @Override
    public long getDifference(TemporaryPlayerClass playerOne, TemporaryPlayerClass playerTwo) {
        return playerOne.getConnectFourRanking().rankDifference(playerTwo.getConnectFourRanking());
    }
}
