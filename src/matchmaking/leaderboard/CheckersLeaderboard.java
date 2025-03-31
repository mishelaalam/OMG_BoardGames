package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;




//my plan is we create three different leaderboard but use the same mode, for this one it's "Checkersleadarboard"
public class CheckersLeaderboard extends AbstractLeaderboard{
    @Override
    public int addPlayer(String gameName, String region) {
        if (!gameName.equals("checkers")) {
            throw new IllegalArgumentException("Invalid game name");
        }
        return playerData.addPlayer(gameName, region);
    }

    @Override
    //public MultiTypeELORanking getPlayer(int playerID) {
        return playerData.getPlayer(playerID);
    }

    @Override
    public void updateRanking(int player1ID, int player2ID, boolean isTie, RankingType type) {
        //MultiTypeELORanking player1 = playerData.getPlayer(player1ID);
        //MultiTypeELORanking player2 = playerData.getPlayer(player2ID);

        AbstractELORanking playRank1, playRank2;

        //switch (type){
            //case PERMANENT:
                //playRank1 = player1.getPermanent();
                //playRank2 = player2.getPermanent();
                //break;

            //case WEEKLY:
                //playRank1 = player1.getWeekly();
                //playRank2 = player2.getWeekly();
                //break;

            //case SEASONAL:
                //playRank1 = player1.getSeasonal();
                //playRank2 = player2.getSeasonal();
                //break;

            //default:
                //throw new IllegalArgumentException("Unknown Ranking type " + type);
        //}

        if (isTie){
            player1.playerTie(playRank2);
            playRank2.playerTie(playRank1);
        }
        else{
            playRank1.playerWin(playRank2);
            playRank1.playerLose(playRank2);
        }

        playerData.updatePlayer(player1ID, player1);
        playerData.updatePlayer(player2ID, player2);
    }

}
// Help me make the test file for each game's leaderboard