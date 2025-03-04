package matchmaking.eloranking;

public class ConnectFourELORanking extends AbstractELORanking {
    static {
        KVALUE = 20; // KValue being used whenever ELO is updated is 32.
    }

    public ConnectFourELORanking() {
        super(1000); // Default ELO Value for a new player is 1000.
    }
}
