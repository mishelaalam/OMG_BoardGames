package matchmaking;
import matchmaking.eloranking.*;
import java.util.Queue;
import java.util.LinkedList;

public class SkillBasedMatchmaking {
    Queue<TemporaryPlayerClass> playerQueue;

    public SkillBasedMatchmaking(Queue<TemporaryPlayerClass> playerQueue) {
        this.playerQueue = playerQueue;
    }

    // Basic Queue functions

    public Queue<TemporaryPlayerClass> getPlayerQueue() {
        return this.playerQueue;
    }

    public void addPlayer(TemporaryPlayerClass player) {
        getPlayerQueue().add(player);
    }

    public TemporaryPlayerClass removePlayer() {
        return getPlayerQueue().remove();
    }
}
