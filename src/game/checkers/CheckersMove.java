package game.checkers;

public class CheckersMove {
    /***
     * Represents a move in a Checkers game.
     * Stores the starting position, destination position, and whether the move is a capture.
     */

    // The row where the move starts
    private final int fromRow;
    // The column where the move starts
    private final int fromColumn;
    // The row where the move ends
    private final int toRow;
    // The column where the move ends
    private final int toColumn;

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
        this.fromRow = fromRow;
        this.fromColumn = fromColumn;
        this.toRow = toRow;
        this.toColumn = toColumn;
    }

    public int getFromRow() {
        return fromRow;
    }

    public int getFromColumn() {
        return fromColumn;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToColumn() {
        return toColumn;
    }

    /**
     * Returns a string representation of this move.
     * @return a string in the format "Move from (fromRow, fromCol) to (toRow, toCol)"
     */
    @Override
    public String toString() {
        return "Move from (" + fromRow + ", " + fromColumn + ") to (" + toRow + ", " + toColumn + ")";
    }
}
