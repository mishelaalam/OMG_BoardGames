package matchmaking;

public class Match {
    TemporaryPlayerClass playerOne;
    TemporaryPlayerClass playerTwo;
    boolean matchFull;

    public Match(TemporaryPlayerClass playerOne, TemporaryPlayerClass playerTwo, boolean matchFull) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.matchFull = matchFull;
    }

    public TemporaryPlayerClass getPlayerOne() {
        return playerOne;
    }

    public void setPlayerOne(TemporaryPlayerClass playerOne) {
        this.playerOne = playerOne;
    }

    public TemporaryPlayerClass getPlayerTwo() {
        return playerTwo;
    }

    public void setPlayerTwo(TemporaryPlayerClass playerTwo) {
        this.playerTwo = playerTwo;
    }

    public boolean isMatchFull() {
        return matchFull;
    }

    public void setMatchFull(boolean matchFull) {
        this.matchFull = matchFull;
    }

    public static Match matchPlacementAfterChallengeRequest(TemporaryPlayerClass challenger, TemporaryPlayerClass recipient, boolean accepted) {
        if (accepted) {
            return new Match(challenger, recipient, true);
        } else {
            return null;
        }
    }
}
