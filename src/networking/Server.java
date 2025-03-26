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
}