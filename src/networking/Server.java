package networking;

import matchmaking.TemporaryPlayerClass;
import matchmaking.AbstractSkillBasedMatchmaking;
import java.util.Queue;
import java.util.ArrayList;

public class Server {
    // Uses the matchmaking team's queue and match list
    private AbstractSkillBasedMatchmaking matchmakingSystem;
    private Queue<TemporaryPlayerClass> playerQueue; // Shared with matchmaking
    private ArrayList<Match> activeMatches; // Shared with matchmaking

    public Server() {
        //
        this.playerQueue = new java.util.LinkedList<>();
        this.activeMatches = new ArrayList<>();
        this.matchmakingSystem = new CheckersSkillBasedMatchmaking(playerQueue, activeMatches);
        this.matchmakingSystem = new TicTacToeSkillBasedMatchmaking(playerQueue, activeMatches);
        this.matchmakingSystem = new ConnectFourSkillBasedMatchmaking(playerQueue, activeMatches);
    }

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     * @param - the initialized player object
     * @return - a print statement of player being added to queue
     */
    // this function is for adding the player to the queue using addPlayer method
    public void addPlayerToQueue(TemporaryPlayerClass player) {
        matchmakingSystem.addPlayer(player);
        System.out.println("[Server] " + player.getPlayerID() + "added to matchmaking queue");
        processMatchmaking();
    }

    /**
     * @pre - player is in the matchmaking queue
     * @post - player no longer in matchmaking queue (is not playing/matched)
     *
     * @return - print the player vs player
     */
    // function to process the queue (based heavily from abstract matchmaking class)
    private void processMatchmaking() {
        while (!playerQueue.isEmpty()) {
            TemporaryPlayerClass player = matchmakingSystem.removePlayer();
            boolean matchFound = matchmakingSystem.findMatch(player);
            if (matchFound) {
                Match latestMatch = activeMatches.get(activeMatches.size() - 1);
                System.out.println(latestMatch.getPlayerOne().getPlayerID() +
                        " playing with " + latestMatch.getPlayerTwo().getPlayerID());
            }
        }
    }
}