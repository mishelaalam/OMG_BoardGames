package game;

public abstract class Board {
    private int rows; // Number of rows for the board

    private int columns; // Number of columns for the board
    private Piece[][] grid;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
    }
    public int getRows() {
        return this.rows;
    }

    public int getCols() {
        return this.columns;
    }


}
