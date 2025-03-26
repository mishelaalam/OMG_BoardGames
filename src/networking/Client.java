package networking;

import matchmaking.Match;
import matchmaking.TemporaryPlayerClass;
import java.util.Optional;

public class MatchmakingClient {

    private final String playerId;
    private final int ranking;

    public MatchmakingClient(String playerId, int ranking) {
        this.playerId = playerId;
        this.ranking = ranking;
    }

    public Optional<Match> requestMatch() {
        System.out.println("matching with " + playerId);

        // Call the server stub to simulate communication
        MatchmakingServer server = new MatchmakingServer();
        return server.handleMatchRequest(new TemporaryPlayerClass(playerId, ranking));
    }
}
