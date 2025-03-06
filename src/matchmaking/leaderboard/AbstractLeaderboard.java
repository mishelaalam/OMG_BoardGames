package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;
import java.util.*;

public abstract class AbstractLeaderboard {
    protected PlayerData playerData;

    public AbstractLeaderboard() {
        playerData = new PlayerData();
    }
    public abstract AbstractELORanking getPlayer(int playerID);

    public abstract int addPlayer(String gamename);

    public abstract void updateRanking(int winnerID, int loserID);

}
