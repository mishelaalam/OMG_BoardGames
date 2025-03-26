package networking;

import matchmaking.TemporaryPlayerClass;
import matchmaking.AbstractSkillBasedMatchmaking;
import java.util.Queue;
import java.util.ArrayList;

public class Server {
    // uses the matchmaking team queue and match list
    private AbstractSkillBasedMatchmaking matchmakingSystem;
    private Queue<TemporaryPlayerClass> playerQueue;
    private ArrayList<Match> activeMatches;
}