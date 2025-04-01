package matchmaking.leaderboard;

import java.util.*;
import matchmaking.eloranking.AbstractELORanking;

public abstract class AbstractLeaderboard {
    protected PlayerData playerData;

    public AbstractLeaderboard() {
        playerData = new PlayerData();
    }
    public abstract AbstractELORanking getPlayer(int playerID);
    //public enum RankingType {
        //PERMANENT, SEASONAL, WEEKLY
    //}

    public abstract int addPlayer(String gameName);

    public abstract void updateRanking(int player1ID, int player2ID, boolean isTie);

    /*public Map<Integer, AbstractELORanking> getLeaderboard(String region, RankingType type) {
        //if (region == null || region.isEmpty()) {
            //region = "Global";
        //}
            //Map<Integer, MultiTypeELORanking> playerRegion = playerData.getPlayerRegion(region);
            //Map<Integer, AbstractELORanking> selectedType = new HashMap<>();

        //for (Map.Entry<Integer, MultiTypeELORanking> entry : playerRegion.entrySet()) {
            //AbstractELORanking rank;
            //switch (type){
                //case PERMANENT:
                    //rank = entry.getValue().getPermanent();
                    //break;
                //case WEEKLY:
                    //rank = entry.getValue().getWeekly();
                    //break;
                //case SEASONAL:
                    //rank = entry.getValue().getSeasonal();
                    //break;
                //default:
                    //throw new IllegalStateException("Unknown ranking tier: " + type);
            //}
            //selectedType.put(entry.getKey(), rank);
        //}
            //return ascendingSort(playerData.getPlayerRegion(region));
            //return ascendingSort(selectedType);
        }*/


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

    /**
     * Arranges a database of players in descending order.
     * @param database The database to sort
     * @return A map of String and ELO Rankings for players in descending order based on player ELO rankings
     */

    private static Map<String, AbstractELORanking> descendingSort(Map<String, AbstractELORanking> database) {
        // Convert map entries into a list for sorting
        List<Map.Entry<String, AbstractELORanking>> mapEntriesList = new ArrayList<>(database.entrySet());

        // Sort the list in descending order based on the ELO ranking values
        mapEntriesList.sort(Map.Entry.<String, AbstractELORanking>comparingByValue().reversed());

        // Create a LinkedHashMap to store sorted values (maintains insertion order)
        Map<String, AbstractELORanking> sortedDatabaseDescending = new LinkedHashMap<>();

        mapEntriesList.forEach(entry -> sortedDatabaseDescending.put(entry.getKey(), entry.getValue()));

        return sortedDatabaseDescending; // Return the sorted map in descending order
    }
}
