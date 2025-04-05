package game;


/**
 * Represents a placeholder or empty piece on the game board.
 *
 * <p>This class is used to indicate that a particular board position does not currently
 * contain a valid game piece. It extends {@link Piece} but does not represent an actual player.</p>
 */
public class NullPiece extends Piece {


    /**
     * Constructs a {@code NullPiece} with no owner and an invalid player number.
     *
     * <p>Note: This piece has {@code null} as its owner and {@code -1} as its player number,
     * which are intended to signify that it is not associated with any real player.</p>
     */
    public NullPiece() {
        super(null, -1); // assigns the playNumber to an invalid number

    }

    /**
     * Returns a string representation of the null piece.
     *
     * @return "*" to indicate an empty or unoccupied space
     */
    @Override
    public String toString() {
        return "*";
    }
}
