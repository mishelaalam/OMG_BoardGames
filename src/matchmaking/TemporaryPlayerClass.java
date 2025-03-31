package matchmaking;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.ArrayList;

public class TemporaryPlayerClass {
    private ArrayList<AbstractELORanking> rankingList;
    String playerID;

    public TemporaryPlayerClass(ArrayList<AbstractELORanking> rankingList, String playerID) {
        this.rankingList = rankingList;
        CheckersELORanking checkersELORanking = new CheckersELORanking();
        ConnectFourELORanking connectFourELORanking = new ConnectFourELORanking();
        TicTacToeELORanking ticTacToeELORanking = new TicTacToeELORanking();
        this.rankingList.add(checkersELORanking);
        this.rankingList.add(connectFourELORanking);
        this.rankingList.add(ticTacToeELORanking);
        this.playerID = playerID;
    }

    public String getPlayerID() {
        return playerID;
    }

    public AbstractELORanking getCheckersRanking() {
        return getRankingList().getFirst();
    }

    public AbstractELORanking getConnectFourRanking() {
        return getRankingList().get(1);
    }

    public AbstractELORanking getTicTacToeRanking() {
        return getRankingList().getLast();
    }

    public ArrayList<AbstractELORanking> getRankingList() {
        return rankingList;
    }
}
