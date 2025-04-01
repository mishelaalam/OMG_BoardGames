package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.*;
public class PlayerData {
    private final Map<Integer, AbstractELORanking> players;
    //private final Map<Integer, String> regionSelect;
    private int addPlayerID;

    public PlayerData() {
        this.players = new HashMap<>();
        //this.regionSelect = new HashMap<>();
        this.addPlayerID = 1;
    }

    public int addPlayer(String gameName) {
        AbstractELORanking newPlayer;
        switch (gameName.toLowerCase()) {
            case "checkers":
                newPlayer = new CheckersELORanking();
                break;
            case "connect_four":
                newPlayer = new ConnectFourELORanking();
                break;
            case "tic_tac_toe":
                newPlayer = new TicTacToeELORanking();
                break;
            default:
                throw new IllegalArgumentException("Invalid game name");
        }
        //MultiTypeELORanking Player = new MultiTypeELORanking(newPlayer);
        int playerID = addPlayerID++;
        players.put(playerID, newPlayer);
        //if (region == null || region.isEmpty()) {
        //region = "Global";
        //}
        //regionSelect.put(playerID, region);
        return playerID;
    }

    public AbstractELORanking getPlayer(int playerID) {

        return players.get(playerID);
    }

    public Map<Integer, AbstractELORanking> getAllPlayers() {
        return players;
    }

    //public String getRegion(int playerID) {
    //return regionSelect.get(playerID);
    //}

    public void updatePlayer(int playerID, AbstractELORanking player) {
        players.put(playerID, player);
    }

    public Map<Integer, AbstractELORanking> getPlayerRegion() {
        //Map<Integer, MultiTypeELORanking> playerRegion = new HashMap<>();
        //for (Integer playerID : regionSelect.keySet()) {
        //String regionName = regionSelect.get(playerID);
        //if (region.equals(regionName) || region.equals("Global")) {
        //playerRegion.put(playerID, players.get(playerID));
        //}
        //}
        return players;
    }

    public void resetPlayersRank() {
        for (AbstractELORanking player : players.values()) {
            player.reset();
        }
    }
}

//

