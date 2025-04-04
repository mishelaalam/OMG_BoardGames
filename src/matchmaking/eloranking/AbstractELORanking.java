package matchmaking.eloranking;
import java.lang.*;

public abstract class AbstractELORanking implements Comparable<AbstractELORanking> {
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

    /**
     * Compares the rank of two AbstractELORankings
     * @param other The ELO ranking to be compared.
     * @return 0 if ELO rankings are equal, a value less than 0 if other.rank > this.rank, and a value
     * greater than 0 if other.rank < this.rank
     */
    @Override
    public int compareTo(AbstractELORanking other) {
        return Long.compare(this.rank, other.rank);
    }

    public void reset(){
        setRank(1000); // feel free to change the default score
    }
}
