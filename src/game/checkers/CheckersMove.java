package game.checkers;

import game.Move;

public class CheckersMove extends Move {
    /***
     * Represents a move in a Checkers game.
     * Stores the starting position, destination position, and whether the move is a capture.
     */

    // The row where the move starts
    private final int originRow;
    // The column where the move starts
    private final int originColumn;


    public boolean isCapture() {
        return isCapture;
    }


    // Indicates whether this move captures an opponent's piece
    private boolean isCapture;


    /**
     * Constructs a CheckersMove with specified starting and ending coordinates.
     * @param fromRow the starting row
     * @param fromColumn the starting column
     * @param toRow  the destination row
     * @param toColumn the destination column
     */
    public CheckersMove(int fromRow, int fromColumn, int toRow, int toColumn) {
        super(toRow, toColumn);
        this.originRow = fromRow;
        this.originColumn = fromColumn;
    }

    public int getOriginRow() {
        return originRow;
    }

    public int getOriginColumn() {
        return originColumn;
    }



//    /**
//     * Returns a string representation of this move.
//     * @return a string in the format "Move from (fromRow, fromCol) to (toRow, toCol)"
//     */
//    @Override
//    public String toString() {
//        return "Move from (" + originRow + ", " + originColumn + ") to (" + getGoalRow() + ", " + getGoalColumn() + ")";
//    }
}
