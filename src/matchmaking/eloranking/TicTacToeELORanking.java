package matchmaking.eloranking;

public class TicTacToeELORanking extends AbstractELORanking {
    static {
        KVALUE = 16; // KValue being used whenever ELO is updated is 32.
    }

    public TicTacToeELORanking() {
        super(1000); // Default ELO Value for a new player is 1000.
    }
}
