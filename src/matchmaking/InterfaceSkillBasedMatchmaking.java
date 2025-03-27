package matchmaking;

public interface InterfaceSkillBasedMatchmaking {
    long getDifference(TemporaryPlayerClass playerOne, TemporaryPlayerClass playerTwo);
    boolean findMatch(TemporaryPlayerClass player, int threshold);
}
