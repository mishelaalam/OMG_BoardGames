package networking;

import matchmaking.Match;
import matchmaking.MatchmakingService;
import matchmaking.TemporaryPlayerClass;
import java.util.Optional;

public class MatchmakingServer {

    private final MatchmakingService matchmakingService;

    public MatchmakingServer() {
        this.matchmakingService = new MatchmakingService();
    }

    public Optional<Match> handleMatchRequest(TemporaryPlayerClass player) {
        System.out.println("Processing matchmaking request for player: " + player.getPlayerId());

        // calls the matchmaking logic (just a rough stub for now)
        return matchmakingService.findMatch(player);
    }
}
