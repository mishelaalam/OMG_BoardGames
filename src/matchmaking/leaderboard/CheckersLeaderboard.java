package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;

//my plan is we create three different leaderboard but use the same mode, for this one it's "Checksleadarboard"
public class CheckersLeaderboard extends AbstractLeaderboard{
    @Override
    public int addPlayer(String gamename) {
        if (!gamename.equals("checkers")) {
            throw new IllegalArgumentException("Invalid gamename");
        }

        return playerData.addPlayer(gamename);
    }

    public AbstractELORanking getPlayer(int playerID) {
        return playerData.getPlayer(playerID);
    }

    @Override
    public void updateRanking(int winnerID, int loserID) {

    }
}
