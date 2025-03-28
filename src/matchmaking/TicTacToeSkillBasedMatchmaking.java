package matchmaking;

import java.util.ArrayList;
import java.util.Queue;
import utilities.User;

public class TicTacToeSkillBasedMatchmaking extends AbstractSkillBasedMatchmaking {

    protected TicTacToeSkillBasedMatchmaking(Queue<User> playerQueue, ArrayList<Match> findingOpponentMatches) {
        super(playerQueue, findingOpponentMatches, GameType.TIC_TAC_TOE);
    }

    @Override
    public long getDifference(User playerOne, User playerTwo) {
        return playerOne.getTicTacToeRanking().rankDifference(playerTwo.getTicTacToeRanking());
    }
}
