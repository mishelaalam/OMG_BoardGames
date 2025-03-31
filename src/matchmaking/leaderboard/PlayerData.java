package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.*;
public class PlayerData {
    private final Map<Integer, AbstractELORanking> players;
    private int addPlayerID;

    public PlayerData() {
        this.players = new HashMap<>();
        this.addPlayerID = 1;
    }

    public int addPlayer(String gameName) {
        AbstractELORanking newPlayer;
        switch (gameName.toLowerCase()) {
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
                throw new IllegalArgumentException("Invalid game name");
        }

        int playerID = addPlayerID++;
        players.put(playerID, newPlayer);
        return playerID;
    }

    public AbstractELORanking getPlayer(String playerID) {
        return players.get(playerID);
    }

    public void updatePlayer(String playerID, AbstractELORanking player){
        players.put(playerID, player);
    }
}
