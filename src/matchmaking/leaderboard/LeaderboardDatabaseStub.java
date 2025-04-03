package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import java.util.*;

public class LeaderboardDatabaseStub {
    private final Map<Integer, AbstractELORanking> database;

    public LeaderboardDatabaseStub() {
        database = new HashMap<>();
    }

    public void playerData(int playerID, AbstractELORanking player){
        database.put(playerID, player);
        System.out.println("Player " + playerID + " has been added to the database");
    }

    public AbstractELORanking getPlayerData(int playerID){
        return database.get(playerID);
    }

    /**
     * Retrieves the leaderboard database
     * @return The database of the leaderboard
     */
    public Map<Integer, AbstractELORanking> getDatabase() {
        return this.database;
    }
}
