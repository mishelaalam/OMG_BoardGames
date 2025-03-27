package game.checkers;

import game.Piece;
import game.Player;

public class CheckersPiece extends Piece {

    // Indicates whether the piece is still in play (not captured)
    private boolean isAlive = true;
    // Indicates whether this piece has been promoted to a "king"
    private boolean isKing = false;

    // Constructor: takes the owner (a Player object) and the player's number
    public CheckersPiece(Player owner, int playerNum) {
        // Calls the constructor of the superclass (Piece) to initialize common properties
        super(owner, playerNum);
    }

    @Override
    public String toString() {
        if (isAlive && !isKing) {
            return "you guys decideee";
        } else if (isAlive && isKing) {
            return "adfa";
        }

        return "*"; // BETTER YET, WHEN A PIECE DIES,
                    // JUST CREATE ANOTHER NULL PIECE AND REPLEACE IT THERE
    }

    /**
     * Promotes this checker piece.
     */
    public void promote(){

    }

    /**
     * Removes this checker piece from the board.
     */
    public void remove(){

    }
}
