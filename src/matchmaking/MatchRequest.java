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

    public User getChallenger() {
        return challenger;
    }

    public void setChallenger(User challenger) {
        this.challenger = challenger;
    }

    public User getRecipient() {
        return recipient;
    }

    public void setRecipient(User recipient) {
        this.recipient = recipient;
    }

    public GameType getGameType() {
        return gameType;
    }

    public void setGameType(GameType gameType) {
        this.gameType = gameType;
    }

    // TODO: Figure out how Matches will be sent to a game.
    public Match acceptRequest() {
        getRecipient().getMatchRequests().remove(getChallenger().getUsername()); // Remove challenger's match request from recipient's request list.
        return new Match(getChallenger(), getRecipient(), true, getGameType());
    }

    public void declineRequest() {
        getRecipient().getMatchRequests().remove(getChallenger().getUsername()); // Remove challenger's match request from recipient's request list.
        // TODO: Challenger will be notified that the challenge has been rejected
    }

}
