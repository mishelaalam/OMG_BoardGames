package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;

public class Database {
    // data will be stored in a hashmap with the unique player username (ID) as the key to search from the database
    private final Map<Integer, String> data = new HashMap<>();
    public final Map<String, List<MatchResult>> matchHistory = new HashMap<>(); // GameType -> List<MatchResult>
    private final Map<String, List<String>> leaderboards = new HashMap<>();
    private final Map<String, PlayerRecord> playerRecords = new HashMap<>();
    private PlayerData playerData;

    // initialize the player
    public Database() {
        this.playerData = new PlayerData();
    }

    // initialize the constructor for match result details
    public static class MatchResult {
        public final String player1Id; // will be username
        public final String player2Id; // will be username
        public final String winnerId; // will be username
        public final long timestamp;

        public MatchResult(String player1Id, String player2Id, String winnerId) {
            this.player1Id = player1Id;
            this.player2Id = player2Id;
            this.winnerId = winnerId;
            this.timestamp = System.currentTimeMillis();
        }
    }

    // initialize another constructor for the player record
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
     * this function will be implemented by matchmaking team, just a helper placeholder here
     */
    private void updateLeaderboardRankings(String gameType, String player1Id, String player2Id, String winnerId) {
        // update ranking here (or maybe it should be handled in server or in matchmaking?)
    }

    /**
     * @param gameType - what game is played
     * @param player1Id - the id of the player 1
     * @param player2Id - the id of the player 2
     * @param isTie - boolean to determine if the game was a tie
     *
     * this function will update the leaderboard it is then sorted by matchmaking
     */
    public void updateLeaderboard(String gameType, String player1Id, String player2Id, boolean isTie)
    {
        String winnerId;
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

    /**
     * @param player1Id - the id of player 1
     * @param player2Id - the id of player 2
     *
     * helper function for updating leaderboard (mainly for testing)
     */
    private String determineWinner(String player1Id, String player2Id) {
        // random but we can implement a real determination based on the actual game result
        return Math.random() > 0.5 ? player1Id : player2Id; // 50/50 chance of winner (helper for testing)
    }

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public List<String> getTopPlayers(String gameType) {
        List<String> topPlayers;
        if (leaderboards.containsKey(gameType)) {
            topPlayers = leaderboards.get(gameType);
        }
        else {
            topPlayers = new ArrayList<>();
        }
        System.out.print(topPlayers); //for testing
        return topPlayers;
    }

    /**
     * @param player1Id player 1
     * @param player2Id player 2
     * @param winnerId who the winner is
     *
     * this function is to update the win lose record
     */
    public void updatePlayerRecords(String player1Id, String player2Id, String winnerId) {
        // computeIfAbsent is for adding to when data isnt there yet (edge cases for new player)
        PlayerRecord p1Record = playerRecords.computeIfAbsent(player1Id, k -> new PlayerRecord());
        PlayerRecord p2Record = playerRecords.computeIfAbsent(player2Id, k -> new PlayerRecord());

        // if there is no winner add the tie record to both players
        if (winnerId == null) {
            p1Record.ties++;
            p2Record.ties++;
        } 
        // if player one is determined as winner add to the player 1 win record, and add to player 2 lose record
        else if (winnerId.equals(player1Id)) {
            p1Record.wins++;
            p2Record.losses++;
        } 
        // if player one is determined as winner add to the player 2 win record, and add to player 1 lose record
        else if (winnerId.equals(player2Id)) {
            p1Record.losses++;
            p2Record.wins++;
        }
    }

    /**
     * @param username
     *
     * getter for player ranking
     */
    public AbstractELORanking getPlayerRanking(String username) {
        AbstractELORanking ranking = playerData.getPlayer(username); // playerID is string not int but matchmaking code for now still uses int: will cause errors
        System.out.print(ranking); // for testing
        return ranking;
    }

    /**
     * @param playerId player ID (again should be string)
     *
     * getter function for client to call and get the player record
     */
    public PlayerRecord getPlayerRecord(String playerId) {
        return playerRecords.getOrDefault(playerId, new PlayerRecord());
    }
}


