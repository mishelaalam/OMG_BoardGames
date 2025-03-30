package matchmaking;
import utilities.User;

public class Match {
    User playerOne;
    User playerTwo;
    boolean matchFull;
    GameType gameType;

    public Match(User playerOne, User playerTwo, boolean matchFull,GameType gameType) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.matchFull = matchFull;
        this.gameType = gameType;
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

    public void removePlayerTwo() {
        setPlayerTwo(null);
    }

    public void removePlayerOne() {
        setPlayerOne(null);
    }

    public void checkIfFull() {
        setMatchFull(getPlayerOne() != null && getPlayerTwo() != null);
    }
}
