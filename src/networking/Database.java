package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;

public class Database {
    // data will be stored in a hashmap with the unique player username (or ID for now) as the key to search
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

    /**
     * @param playerId
     *
     * getter for player ranking
     */
    public AbstractELORanking getPlayerRanking(int playerId) {
        AbstractELORanking ranking = playerData.getPlayer(playerId);
        return ranking;
    }

    /**
     * @param gameType   the game type the user is playing
     * @param player1Id  the id of player 1 (to display the winner/loser)
     * @param player2Id  the id of player 2 (to display the winner/loser)
     * @param isTie      checking if the game is a tie
     *
     * this function is to update the leaderboard database
     */
    public void updateLeaderboard(String gameType, int player1Id, int player2Id, boolean isTie) {
        // this will take some time
    }

    /**
     * @param gameType the game type
     * @return the list of player id
     *
     * this function is a getter for getting the top 10 player on the leaderboard ( mainly for UI)
     */
    public List<Integer> getTopPlayers(String gameType) {
        List<Integer> topPlayers = new ArrayList<>();
        for (int i = 1; i <= 10; i++) topPlayers.add(i);
        return topPlayers;
    }
}
