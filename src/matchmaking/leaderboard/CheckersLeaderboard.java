package matchmaking.leaderboard;

import matchmaking.eloranking.AbstractELORanking;




//my plan is we create three different leaderboard but use the same mode, for this one it's "Checkersleadarboard"
public class CheckersLeaderboard extends AbstractLeaderboard{
    @Override
    public int addPlayer(String gameName) {
        if (!gameName.equalsIgnoreCase("checkers")) {
            throw new IllegalArgumentException("Invalid game name");
        }
        return playerData.addPlayer(gameName);
    }

    @Override
    public AbstractELORanking getPlayer(int playerID) {
        return playerData.getPlayer(playerID);
    }

    @Override
    public void updateRanking(int player1ID, int player2ID, boolean isTie) {
        AbstractELORanking player1 = playerData.getPlayer(player1ID);
        AbstractELORanking player2 = playerData.getPlayer(player2ID);

        //AbstractELORanking playRank1, playRank2;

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
            player1.playerTie(player2);
            player2.playerTie(player1);
        }
        else{
            player1.playerWin(player2);
            player1.playerLose(player2);
        }

        playerData.updatePlayer(player1ID, player1);
        playerData.updatePlayer(player2ID, player2);
    }

}
// Help me make the test file for each game's leaderboard