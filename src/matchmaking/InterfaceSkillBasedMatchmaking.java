package matchmaking;

import utilities.User;

public interface InterfaceSkillBasedMatchmaking {
    long getDifference(User playerOne, User playerTwo);
    boolean findMatch(User player, int threshold);
}
