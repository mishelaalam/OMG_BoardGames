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

    public int getFromRow() {
        return fromRow;
    }

    public void setFromRow(int fromRow) {
        this.fromRow = fromRow;
    }

    public int getFromColumn() {
        return fromColumn;
    }

    public void setFromColumn(int fromColumn) {
        this.fromColumn = fromColumn;
    }

    public int getToRow() {
        return toRow;
    }

    public void setToRow(int toRow) {
        this.toRow = toRow;
    }

    public int getToColumn() {
        return toColumn;
    }

    public void setToColumn(int toColumn) {
        this.toColumn = toColumn;
    }

    public boolean isCapture() {
        return isCapture;
    }

    public void setCapture(boolean capture) {
        isCapture = capture;
    }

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
