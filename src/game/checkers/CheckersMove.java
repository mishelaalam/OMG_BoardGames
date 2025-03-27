package game.checkers;

public class CheckersMove {
    /***
     * Represents a move in a Checkers game.
     * Stores the starting position, destination position, and whether the move is a capture.
     */

    // The row where the move starts
    private int fromRow;
    // The column where the move starts
    private int fromColumn;
    // The row where the move ends
    private int toRow;
    // The column where the move ends
    private int toColumn;
    // Indicates whether this move captures an opponent's piece
    private boolean isCapture;


    /**
     * Returns a string representation of this move.
     * @return Currently returns the default Object toString().
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
