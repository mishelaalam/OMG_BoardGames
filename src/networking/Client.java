package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;

public class Client {
    // the networking team agreed on String as "playerID" or username but since matchmaking uses int this will be int for now
    private final String playerId;
    private final Server server;
    private final Database database;

    // initialize the database and the server constructor
    public Client(String playerId, Server server, Database database) {
        this.playerId = playerId;
        this.server = server;
        this.database = database;
    }

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     * Create a TemporaryPlayerClass (from matchmaking team's code) for stub and make that player join the queue
     */
    public void joinQueue() {
        TemporaryPlayerClass player = new TemporaryPlayerClass(new ArrayList<>(), playerId); //error here should change temporaryPLayerClass from matchmaking to String
        server.addPlayerToQueue(player); // call the servers adding player to queue method
    }

    /**
     * @pre - player joined a match
     * @post - the match detailed is returned and synced to the server
     * @param match- the match detail
     *
     */
    public void onMatchFound(Match match) {
        System.out.println("match found: " + match);
        // will notify the server of match found
    }

    /**
     * @pre - player exists
     * @post - player record displayed
     *
     */
    public void displayRecord() {
        Database.PlayerRecord record = database.getPlayerRecord(playerId);
        System.out.printf("Player %s: %d wins, %d losses, %d ties%n", playerId, record.wins, record.losses, record.ties);
        // print for now gui later
    }

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public void requestTopPlayers(String gameType) {
        List<String> topPlayers = server.getTopPlayers(gameType);
        System.out.println("top 10 players of " + gameType + ": " + topPlayers);
    }

    /**
     * @param player1Id - the player 1s id
     * @param player2Id - the player 1s id
     * @param winnerId - the player 1s id
     * @post the player record is updated
     *
     * function to call the server's update player record method
     */
    public void updatePlayerRecords(String player1Id, String player2Id, String winnerId) {
        server.updatePlayerRecords(player1Id, player2Id, winnerId);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player ranking from database
     */
    public void requestPlayerRanking(String playerId) {
        AbstractELORanking ranking = server.getPlayerRanking(playerId);
        System.out.println(playerId + " in ranked at " + ranking);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player record from the database
     */
    public void requestPlayerRecord(String playerId) {
        Database.PlayerRecord record = server.getPlayerRecord(playerId);
        System.out.printf("%s: %d wins: %d, loss: %d tie: %n", playerId, record.wins, record.losses, record.ties);
    }
}