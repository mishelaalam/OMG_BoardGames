package matchmaking.leaderboard;

import java.util.*;
import matchmaking.eloranking.AbstractELORanking;

public abstract class AbstractLeaderboard {
    protected PlayerData playerData;

    public AbstractLeaderboard() {
        playerData = new PlayerData();
    }
    public abstract AbstractELORanking getPlayer(int playerID);

    public abstract int addPlayer(String gameName, String region);

    public abstract void updateRanking(int player1ID, int player2ID, boolean isTie);

    public Map<Integer, AbstractELORanking> getLeaderboard(String region) {
        if (region == null || region.isEmpty()) {
            region = "Global";
            return ascendingSort(playerData.getPlayerRegion(region));
        }
        else {
            return ascendingSort(playerData.getPlayerRegion(region));
        }
    }


    /**
     * Sorts a database of players in ascending order
     * @param database The database to sort
     * @return A map of Integers and ELO Rankings for players in ascending order based on player ELO rankings
     */

    private static Map<Integer, AbstractELORanking> ascendingSort(Map<Integer, AbstractELORanking> database) {
        /* Creates an ArrayList with the set view of the mappings in the HashMap. Each entry represents a key-value pair
        of the form Map.Entry<Integer, AbstractELORanking>. Allows for reordering elements and accessing by index
         */
        List<Map.Entry<Integer, AbstractELORanking>> databaseList = new ArrayList<>(database.entrySet());
        // Sort entries based on their values (defined by compareTo in AbstractELORanking)
        databaseList.sort(Map.Entry.comparingByValue());

        // Create a new LinkedHashMap to store the sorted entries; maintains insertion order of entries
        Map<Integer, AbstractELORanking> sortedDatabase = new LinkedHashMap<>();

        /* Iterate over the sorted database entry list and insert each key value pair into the sortedDatabase
        LinkedHashMap
         */
        for (Map.Entry<Integer, AbstractELORanking> entry : databaseList) {
            // Will maintain insertion order
            sortedDatabase.put(entry.getKey(), entry.getValue());
        }
        return sortedDatabase; // Returns the sorted database
    }
}
