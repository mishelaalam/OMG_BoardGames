/**
 * seng300_p7_project Match.java
 * Includes User variables to represent both users in a match, a boolean to verify if a match is full, and the type of game
 * @date April 4, 2025
 * @version 1.1
 */

package matchmaking;
import game.OnlineGameController;
import utilities.User;

public class Match {
    User user1;
    User user2;
    boolean matchFull;
    GameType gameType;

    public Match(User user1, User user2, boolean matchFull, GameType gameType) {
        this.user1 = user1;
        this.user2 = user2;
        this.matchFull = matchFull;
        this.gameType = gameType;
    }

    public User getUser1() {
        return user1;
    }

    public void setUser1(User user1) {
        this.user1 = user1;
    }

    public User getUser2() {
        return user2;
    }

    public void setUser2(User user2) {
        this.user2 = user2;
    }

    public boolean isMatchFull() {
        return matchFull;
    }

    public void setMatchFull(boolean matchFull) {
        this.matchFull = matchFull;
    }

    public void removeUser2() {
        setUser2(null);
    }

    public void removeUser1() {
        setUser1(null);
    }

    public void checkIfFull() {
        setMatchFull(getUser1() != null && getUser2() != null);
    }

    /**
     * Retrieves the game type
     * @return The enum GameType associated with the Match
     */
    public GameType getGameType() {
        return this.gameType;
    }

    /**
     * Starts a match
     * @param rows The number of rows
     * @param columns The number of columns
     */
    public void startMatch(int rows, int columns) {
        //OnlineGameController onlineGameController = new OnlineGameController(this, rows, columns);
    }
}
