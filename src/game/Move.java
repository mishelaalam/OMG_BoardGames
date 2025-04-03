package game;

public class Move {

    private final int toRow;
    private final int toColumn;
    public Move (int toRow, int toColumn) {
        this.toRow = toRow;
        this.toColumn = toColumn;
    }

    public int getToRow() {
        return toRow;
    }

    public int getToColumn() {
        return toColumn;
    }
}
