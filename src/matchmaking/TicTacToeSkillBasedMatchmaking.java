package matchmaking;

import java.util.ArrayList;
import java.util.Queue;

public class TicTacToeSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected TicTacToeSkillBasedMatchmaking(Queue<TemporaryPlayerClass> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches);
    }

    @Override
    public long getDifference(TemporaryPlayerClass playerOne, TemporaryPlayerClass playerTwo) {
        return playerOne.getTicTacToeRanking().rankDifference(playerTwo.getTicTacToeRanking());
    }
}
