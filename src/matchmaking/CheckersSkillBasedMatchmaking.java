package matchmaking;

import java.util.ArrayList;
import java.util.Queue;

public class CheckersSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected CheckersSkillBasedMatchmaking(Queue<TemporaryPlayerClass> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches);
    }

    @Override
    public long getDifference(TemporaryPlayerClass playerOne, TemporaryPlayerClass playerTwo) {
        return playerOne.getCheckersRanking().rankDifference(playerTwo.getCheckersRanking());
    }
}
