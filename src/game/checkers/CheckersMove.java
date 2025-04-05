package game.checkers;

import game.Move;

/**
 * The {@code CheckersMove} class represents a move in a Checkers game.
 * It extends the {@code Move} class and stores information about the starting
 * and destination positions of the move, along with whether a move is a capture.
 *
 * <p>This class provides methods to retrieve the starting position of the move,
 * determine if the move is a capture, and access the goal coordinates.</p>
 */
public class CheckersMove extends Move {


    /**The row where the move starts */
    private final int originRow;
    /** The column where the move starts */
     private final int originColumn;

    /**
     * Returns whether the move is a capture.
     *
     * @return {@code true} if the move captures an opponent's piece; {@code false} otherwise
     */
    public boolean isCapture() {
        return isCapture;
    }


    /** Indicates whether this move captures an opponent's piece */
    private boolean isCapture;


    /**
     * Constructs a {@code CheckersMove} with specified starting and ending coordinates.
     * This constructor initializes the move with the starting row and column,
     * and the destination coordinates are passed to the superclass constructor.
     *
     * @param fromRow the starting row
     * @param fromColumn the starting column
     * @param toRow the destination row
     * @param toColumn the destination column
     */
    public CheckersMove(int fromRow, int fromColumn, int toRow, int toColumn) {
        super(toRow, toColumn);
        this.originRow = fromRow;
        this.originColumn = fromColumn;
    }

    /**
     * Returns the row where the move originates.
     *
     * @return the origin row of the move
     */
    public int getOriginRow() {
        return originRow;
    }

    /**
     * Returns the column where the move originates.
     *
     * @return the origin column of the move
     */
    public int getOriginColumn() {
        return originColumn;
    }



    // Uncommented toString method could be added here if needed:
    // /**
    //  * Returns a string representation of this move.
    //  *
    //  * @return a string in the format "Move from (originRow, originCol) to (goalRow, goalCol)"
    //  */
//    @Override
//    public String toString() {
//        return "Move from (" + originRow + ", " + originColumn + ") to (" + getGoalRow() + ", " + getGoalColumn() + ")";
//    }
}
