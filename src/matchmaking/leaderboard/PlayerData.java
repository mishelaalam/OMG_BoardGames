package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

import java.util.*;
public class PlayerData {
    //private final Map<Integer, MultiTypeELORanking> players;
    private final Map<Integer, String> regionSelect;
    private int addPlayerID;

    public PlayerData() {
        this.players = new HashMap<>();
        this.regionSelect = new HashMap<>();
        this.addPlayerID = 1;
    }

    public int addPlayer(String gameName, String region) {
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
        //MultiTypeELORanking Player = new MultiTypeELORanking(newPlayer);
        //int playerID = addPlayerID++;
        //players.put(playerID, Player);
        //if (region == null || region.isEmpty()) {
            //region = "Global";
        //}
        //regionSelect.put(playerID, region);
        //return playerID;
    //}

    //public MultiTypeELORanking getPlayer(int playerID) {

        //return players.get(playerID);
    //}

    //public String getRegion(int playerID) {
        //return regionSelect.get(playerID);
    //}

    //public void updatePlayer(int playerID, MultiTypeELORanking player) {
        //players.put(playerID, player);
    }

    //public Map<Integer, MultiTypeELORanking> getPlayerRegion(String region) {
        //Map<Integer, MultiTypeELORanking> playerRegion = new HashMap<>();
        //for (Integer playerID : regionSelect.keySet()) {
            S//tring regionName = regionSelect.get(playerID);
            //if (region.equals(regionName) || region.equals("Global")) {
                //playerRegion.put(playerID, players.get(playerID));
            //}
        //}
        //return playerRegion;
    //}
//

