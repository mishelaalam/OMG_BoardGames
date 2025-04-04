package game.checkers;

import game.Piece;
import game.Player;

public class CheckersPiece extends Piece {

    // Indicates whether the piece is still in play (not captured)
    private boolean isAlive;
    // Indicates whether this piece has been promoted to a "king"
    private boolean isKing;

    // Constructor: takes the owner (a Player object) and the player's number
    public CheckersPiece(Player owner, int playerNum) {
        // Calls the constructor of the superclass (Piece) to initialize common properties
        super(owner, playerNum);
        this.isAlive = true;
        this.isKing = false;
    }

    @Override
    public String toString() {
        if (isAlive && !isKing) {
            return String.valueOf(this.getPlayerNum());
        } else if (isAlive && isKing) {
            return "K" + this.getPlayerNum();
        }

        return "*"; // BETTER YET, WHEN A PIECE DIES,
                    // JUST CREATE ANOTHER NULL PIECE AND REPLEACE IT THERE
    }

    /**
     * Promotes this checker piece.
     */
    public void promote(){
        isKing = true;
    }

    /**
     * Removes this checker piece from the board.
     */
    public void remove(){
        isAlive = false;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public boolean isKing() {
        return isKing;
    }

//    public void setKing(boolean king) {
//        isKing = king;
//    }
}
