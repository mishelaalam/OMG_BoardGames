package game.checkers;

import game.Piece;
import game.Player;

/**
 * The {@code CheckersPiece} class represents a piece in the Checkers game.
 * It extends the {@code Piece} class and is associated with a specific player.
 * This class manages the state of the piece, including its life status (alive or captured)
 * and whether it has been promoted to a "king."
 *
 * <p>The piece can either be a regular piece or a king. It is also tracked for whether
 * it is alive (not captured) or removed from the board.</p>
 */
public class CheckersPiece extends Piece {

    // Indicates whether the piece is still in play (not captured)
    private boolean isAlive;
    // Indicates whether this piece has been promoted to a "king"
    private boolean isKing;

    /**
     * Creates a new instance of a Checkers piece.
     * This constructor initializes the piece with an owner, a player number, and
     * sets the piece to be alive and not a king by default.
     *
     * @param owner The player who owns this piece
     * @param playerNum The number of the player (1 or 2)
     */
    public CheckersPiece(Player owner, int playerNum) {
        // Calls the constructor of the superclass (Piece) to initialize common properties
        super(owner, playerNum);
        this.isAlive = true;
        this.isKing = false;
    }

    /**
     * Returns a string representation of this Checkers piece.
     *
     * <p>If the piece is alive and not a king, it returns the player's number as a string.
     * If the piece is alive and has been promoted to a king, it appends a "K" to the player's number.
     * If the piece is no longer alive, it returns a "*" to represent a captured piece.</p>
     *
     * @return The string representation of this piece, either the player's number,
     *         the player's number with a "K" if promoted, or "*" if captured.
     */
    @Override
    public String toString() {
        if (isAlive && !isKing) {
            return String.valueOf(this.getPlayerNum());
        } else if (isAlive) {
            return "K" + this.getPlayerNum();
        }
        return "*";  // When a piece dies, it should be replaced with a NullPiece
    }

    /**
     * Promotes this Checkers piece to a "king."
     * Once promoted, the piece gains special movement abilities in the game.
     */
    public void promote(){
        isKing = true;
    }

    /**
     * Removes this Checkers piece from the board.
     * Once removed, the piece is no longer considered in play.
     */
    public void remove(){
        isAlive = false;
    }

    /**
     * Checks if this Checkers piece is still in play.
     *
     * @return {@code true} if the piece is still alive (not captured); {@code false} otherwise
     */
    public boolean isAlive() {
        return isAlive;
    }

    /**
     * Sets the alive status of this Checkers piece.
     *
     * @param alive {@code true} if the piece is to be considered alive, {@code false} otherwise
     */
    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    /**
     * Checks if this Checkers piece has been promoted to a "king."
     *
     * @return {@code true} if the piece is a king; {@code false} otherwise
     */
    public boolean isKing() {
        return isKing;
    }


}
