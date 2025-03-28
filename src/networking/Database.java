package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;

public class Database {
    //data will be stored in a hashmap with the unique player username (or ID for now) as the key to search
    private final Map<Integer, String> data = new HashMap<>();
    private PlayerData playerData;

    public Database() {
        this.playerData = new PlayerData();
    }

    // adding player to the database
    public int addPlayer(String gameName) {
        int playerId = playerData.addPlayer(gameName);
        return playerId;
    }

    // getter for player ranking
    public AbstractELORanking getPlayerRanking(int playerId) {
        AbstractELORanking ranking = playerData.getPlayer(playerId);
        return ranking;
    }
}
