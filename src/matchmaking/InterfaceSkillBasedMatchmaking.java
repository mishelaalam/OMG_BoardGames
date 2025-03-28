package matchmaking;

import user.User;

public interface InterfaceSkillBasedMatchmaking {
    long getDifference(User playerOne, User playerTwo);
    boolean findMatch(User player, int threshold);
}
