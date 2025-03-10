package matchmaking;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.ArrayList;

public class TemporaryPlayerClass {
    private ArrayList<AbstractELORanking> rankingList;
    int playerID;

    public TemporaryPlayerClass(ArrayList<AbstractELORanking> rankingList, int playerID) {
        this.rankingList = rankingList;
        CheckersELORanking checkersELORanking = new CheckersELORanking();
        ConnectFourELORanking connectFourELORanking = new ConnectFourELORanking();
        TicTacToeELORanking ticTacToeELORanking = new TicTacToeELORanking();
        this.rankingList.add(checkersELORanking);
        this.rankingList.add(connectFourELORanking);
        this.rankingList.add(ticTacToeELORanking);
        this.playerID = playerID;
    }

}
