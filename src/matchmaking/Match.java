package matchmaking;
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
        checkAndSetFullCondition();
    }

    public User getUser2() {
        return user2;
    }

    public void setUser2(User user2) {
        this.user2 = user2;
        checkAndSetFullCondition();
    }

    public boolean isMatchFull() {
        return matchFull;
    }

    public void setMatchFull(boolean matchFull) {
        this.matchFull = matchFull;
    }

    public void removeUser2() {
        setUser2(null);
        checkAndSetFullCondition();
    }

    public void removeUser1() {
        setUser1(null);
        checkAndSetFullCondition();
    }

    public void checkAndSetFullCondition() {
        setMatchFull(getUser1() != null && getUser2() != null);
    }
}
