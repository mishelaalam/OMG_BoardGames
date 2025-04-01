/*package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

public class MultiTypeELORanking {
    private AbstractELORanking permanent;
    private AbstractELORanking weekly;
    private AbstractELORanking seasonal;

    public MultiTypeELORanking(AbstractELORanking game) {
        this.permanent = game;
        this.weekly = cloneGame(game);
        this.seasonal = cloneGame(game);
    }

    private AbstractELORanking cloneGame(AbstractELORanking game) {
        if (game instanceof CheckersELORanking) {
            return new CheckersELORanking();
        }

        if (game instanceof ConnectFourELORanking) {
            return new ConnectFourELORanking();
        }

        if (game instanceof TicTacToeELORanking) {
            return new TicTacToeELORanking();
        }

        throw new IllegalArgumentException("Unknown game ranking type");
    }

    public AbstractELORanking getPermanent() {
        return permanent;
    }

    public AbstractELORanking getWeekly() {
        return weekly;
    }

    public AbstractELORanking getSeasonal() {
        return seasonal;
    }

    public void resetWeekly() {
        weekly.setRank(2500);
    }
                                      // I am not really sure what the default K score we use is.
    public void resetSeasonal() {
        seasonal.setRank(2500);
    }

}*/
