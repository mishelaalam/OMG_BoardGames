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

    public void newRanking(AbstractELORanking opponent, double result) {
        // elo system
        double expectedScore = 1/(1 + Math.pow(10, (opponent.getRank() - getRank())/400.0)); // Expected Score
        long changedRank = Math.round(getRank() + this.kValue * (result - expectedScore)); // Calculate new rank using Expected Score
        if (changedRank < 0) { // Prevent elo ranking to go below 0
            setRank(0);
        } else {
            setRank(changedRank);  // Set rank to new score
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

    public void playerLose(AbstractELORanking opponent) {
        newRanking(opponent, LOSS);
    }

    public void playerTie(AbstractELORanking opponent) {
        newRanking(opponent, TIE);
    }
}
