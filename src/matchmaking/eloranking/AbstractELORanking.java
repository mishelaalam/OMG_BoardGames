package matchmaking.eloranking;

public abstract class AbstractELORanking {
    private long rank;

    static final double WIN = 1;    // For ELO ranking calculations, use 1 for "result" argument
    static final double LOSS = 0;   // Same as above but with 0
    static final double TIE = 0.5;  // Same as above but with 0.5

    private final double kValue;          // KValue to be used for calculations: may be different for different game rankings.

    protected AbstractELORanking(long rank, double KValue) {
        this.rank = rank;
        this.kValue = KValue;

    }

    /**
     * This function will use the ELO expected score and
     * ELO update equations to chagne the ranking of both a player and their opponent
     * @param opponent - opponent who this player went against
     * @param result - a win, loss, or a tie (1.0, 0.0, 0.5 respectively)
     */
    public void newRanking(AbstractELORanking opponent, double result) {
        // elo system
        double expectedScore = 1/(1 + Math.pow(10, (opponent.getRank() - getRank())/400.0)); // Expected Score
        long changedRank = Math.round(getRank() + this.kValue * (result - expectedScore)); // Calculate new rank using Expected Score

        double opponentResult = 1 - result;

        double opponentES = 1/(1 + Math.pow(10, (getRank() - opponent.getRank())/400.0)); // Opponent Expected Score
        long opponentCR = Math.round(opponent.getRank() + this.kValue * (opponentResult - opponentES));

        setChangedRanking(changedRank);
        opponent.setChangedRanking(opponentCR);
    }

    public void setChangedRanking(long newRank) {
        if (newRank < 0) {
            setRank(0);
        } else {
            setRank(newRank);
        }
    }

    public long getRank() {
        return this.rank;
    }

    public void setRank(long newRank){
        this.rank = newRank;
    }


    // Win, Lose, or Tie
    public void playerWin(AbstractELORanking opponent) {
        newRanking(opponent, WIN);
    }

    // TODO: May not need when updating both players' ranks.
    public void playerLose(AbstractELORanking opponent) {
        newRanking(opponent, LOSS);
    }

    public void playerTie(AbstractELORanking opponent) {
        newRanking(opponent, TIE);
    }

    public long rankDifference(AbstractELORanking opponent) {
        return Math.abs(getRank() - opponent.getRank());
    }
}
