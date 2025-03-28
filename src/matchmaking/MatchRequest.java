package matchmaking;

import utilities.User;

public class MatchRequest {
    User challenger;
    User recipient;
    GameType gameType;

    public MatchRequest(User challenger, User recipient, GameType gameType) {
        this.challenger = challenger;
        this.recipient = recipient;
        this.gameType = gameType;
    }

}
