package networking;

import matchmaking.*;
import matchmaking.leaderboard.PlayerData;

import java.util.*;

public class Client {
    // the networking team agreed on String as "playerID" or username but since matchmaking uses int this will be int for now
    private final int playerId;
    private final Server server;

    public Client(int playerId, Server server) {
        this.playerId = playerId;
        this.server = server;
    }

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     * Create a TemporaryPlayerClass (from matchmaking team's code) for stub and make that player join the queue
     */
    public void joinQueue() {
        TemporaryPlayerClass player = new TemporaryPlayerClass(new ArrayList<>(), playerId);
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
}