package game;

public abstract class Piece {

    private Player owner;
    private int playerNum;

    public Piece(Player owner, int playerNum) {
        this.owner = owner;
        this.playerNum = playerNum;
    }

    @Override
    public String toString() {
        if (playerNum == 1) {
            return "1";
        }

        return "2";
    }

    public Player getOwner() {
        return owner;
    }


    public int getPlayerNum() {
        return playerNum;
    }
}
