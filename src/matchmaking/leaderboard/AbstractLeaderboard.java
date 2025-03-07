package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;

public abstract class AbstractLeaderboard {
    protected PlayerData playerData;

    public AbstractLeaderboard() {
        playerData = new PlayerData();
    }
    public abstract AbstractELORanking getPlayer(int playerID);

    public abstract int addPlayer(String gameName);

    public abstract void updateRanking(int player1ID, int player2ID, boolean isTie);

}
