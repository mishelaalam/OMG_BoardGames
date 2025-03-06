package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.*;
public class PlayerData {
    private final Map<Integer, AbstractELORanking> players;
    private int addplayerID;


    public PlayerData() {
        this.players = new HashMap<>();
        this.addplayerID = 1;
    }

    public int addPlayer(String gamename) {
        AbstractELORanking newPlayer;
        switch (gamename.toLowerCase()) {
            case "checkers":
                newPlayer = new CheckersELORanking();
                break;
            case "connectfour":
                newPlayer = new ConnectFourELORanking();
                break;
            case "tictactoe":
                newPlayer = new TicTacToeELORanking();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + gamename.toLowerCase());
        }
        int playerID = addplayerID++;
        players.put(playerID, newPlayer);
        return playerID;
    }

    public AbstractELORanking getPlayer(int playerID) {
        return players.get(playerID);
    }

    public void updatePlayer(int playerID, AbstractELORanking player){
        players.put(playerID, player);
    }
}
