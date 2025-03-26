package networking;

import matchmaking.TemporaryPlayerClass;
import java.util.ArrayList;

public class Client {
    private final int playerId; // the networking team agreed on String as "playerID" or username but since matchmaking uses int this will be int for now
    private final Network network;
    private final Database database;

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     */
    public void joinQueue() {
        // Create a TemporaryPlayerClass (from matchmaking team's code)
        TemporaryPlayerClass player = new TemporaryPlayerClass(new ArrayList<>(), playerId);
        network.joinQueue(player); // send the player from client to the server
    }

    /**
     * @pre - player joined a match
     * @post - the match detailed is returned to the server
     *
     * @param - the match detail
     */
    // this function will be called by server class as a confirmation that a match is found
    public void onMatchFound(Match match) {
        System.out.println("[Client " + playerId + "] Match found! Opponent: " +
                (match.getPlayerOne().getPlayerID() == playerId ?
                        match.getPlayerTwo().getPlayerID() : match.getPlayerOne().getPlayerID()));
    }
}