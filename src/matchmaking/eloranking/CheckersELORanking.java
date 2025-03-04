package matchmaking.eloranking;

public class CheckersELORanking extends AbstractELORanking {
    static {
        KVALUE = 32; // KValue being used whenever ELO is updated is 32.
    }

    public CheckersELORanking() {
        super(1000); // Default ELO Value for a new player is 1000.
    }
}
