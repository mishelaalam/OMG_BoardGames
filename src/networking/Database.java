package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;

public class Database {
    // data will be stored in a hashmap with the unique player username (or ID for now) as the key to search
    private final Map<Integer, String> data = new HashMap<>();
    private final Map<String, List<MatchResult>> matchHistory = new HashMap<>(); // GameType -> List<MatchResult>
    private final Map<String, List<Integer>> leaderboards = new HashMap<>();
    private final Map<Integer, PlayerRecord> playerRecords = new HashMap<>();
    private PlayerData playerData;

    public Database() {
        this.playerData = new PlayerData();
    }

    // storing the match result for leaderboard
    public static class MatchResult {
        public final int player1Id;
        public final int player2Id;
        public final Integer winnerId;
        public final long timestamp;

        public MatchResult(int player1Id, int player2Id, Integer winnerId) {
            this.player1Id = player1Id;
            this.player2Id = player2Id;
            this.winnerId = winnerId;
            this.timestamp = System.currentTimeMillis();
        }
    }

    public static class PlayerRecord {
        public int wins;
        public int losses;
        public int ties;

        public PlayerRecord() {
            this.wins = 0;
            this.losses = 0;
            this.ties = 0;
        }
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
     * @param gameType - what game is played
     * @param player1Id - the id (should be username but id for now until matchmaking changes it)
     * @param player2Id - the id of the player 2
     * @param isTie - boolean to determine if the game was a tie
     *
     * this function will update the leaderboard it is then sorted by matchmaking
     */
    public void updateLeaderboard(String gameType, int player1Id, int player2Id, boolean isTie)
    {
        Integer winnerId;
        if (isTie) {
            winnerId = null;
        }
        else {
            winnerId = determineWinner(player1Id, player2Id);
        }

        MatchResult result = new MatchResult(player1Id, player2Id, winnerId);
        matchHistory.computeIfAbsent(gameType, k -> new ArrayList<>()).add(result);
        updateLeaderboardRankings(gameType, player1Id, player2Id, winnerId);
        // will be sorted by matchmaking
    }

    private void updateLeaderboardRankings(String gameType, int player1Id, int player2Id, Integer winnerId) {
       // update ranking here (or maybe it should be handled in server or in matchmaking?)
    }

    /**
     * @param player1Id - the id of player 1
     * @param player2Id - the id of player 2 (again - should be user string)
     *
     * helper function for updating leaderboard
     */
    private int determineWinner(int player1Id, int player2Id) {
        // random but we can implement a real determination based on the actual game result
        return Math.random() > 0.5 ? player1Id : player2Id;
    }

    /**
     * @param gameType the game type
     * @return the list of player id
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public List<Integer> getTopPlayers(String gameType) {
        List<Integer> topPlayers = new ArrayList<>();
        for (int i = 1; i <= 10; i++) topPlayers.add(i);
        return topPlayers;
    }

    /**
     * @param player1Id player 1 (again should be string)
     * @param player2Id player 2
     * @param winnerId the winners id
     *
     * this function is to update the win lose record
     */
    private void updatePlayerRecords(int player1Id, int player2Id, Integer winnerId) {
        // computeIfAbsent is for adding to when data isnt there yet (edge cases for new player)
        PlayerRecord p1Record = playerRecords.computeIfAbsent(player1Id, k -> new PlayerRecord());
        PlayerRecord p2Record = playerRecords.computeIfAbsent(player2Id, k -> new PlayerRecord());

        if (winnerId == null) {
            p1Record.ties++;
            p2Record.ties++;
        } 
        else if (winnerId == player1Id) {
            p1Record.wins++;
            p2Record.losses++;
        } 
        else if (winnerId == player2Id) {
            p1Record.losses++;
            p2Record.wins++;
        }
    }

    /**
     * @param playerId player ID (again should be string)
     *
     * getter function for client to call and get the player record
     */
    public PlayerRecord getPlayerRecord(int playerId) {
        return playerRecords.getOrDefault(playerId, new PlayerRecord());
    }

    // it is late and i forgot that the database should just hold data and most of this function should be in server
    // tomorrow!!
}


