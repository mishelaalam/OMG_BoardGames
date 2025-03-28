package matchmaking;
import utilities.User;

public class Match {
    User playerOne;
    User playerTwo;
    boolean matchFull;

    public Match(User playerOne, User playerTwo, boolean matchFull) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.matchFull = matchFull;
    }

    public User getPlayerOne() {
        return playerOne;
    }

    public void setPlayerOne(User playerOne) {
        this.playerOne = playerOne;
    }

    public User getPlayerTwo() {
        return playerTwo;
    }

    public void setPlayerTwo(User playerTwo) {
        this.playerTwo = playerTwo;
    }

    public boolean isMatchFull() {
        return matchFull;
    }

    public void setMatchFull(boolean matchFull) {
        this.matchFull = matchFull;
    }

    public static Match matchPlacementAfterChallengeRequest(User challenger, User recipient, boolean accepted) {
        if (accepted) {
            return new Match(challenger, recipient, true);
        } else {
            return null;
        }
    }
}
