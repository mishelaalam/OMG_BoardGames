package game;

import game.checkers.CheckersMove;

public abstract class Board {
    private final int rows; // Number of rows for the board

    private final int columns; // Number of columns for the board
    private Piece[][] grid;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        for (int i = rows - 1; i >= 0; i--) {
            for (int j = columns - 1; j >=0; j--) {
                this.grid[i][j] = new NullPiece();
            }
        }
    }

    public int getRows() {
        return this.rows;
    }

    public int getCols() {
        return this.columns;
    }

    @Override
    public String toString() {
        return "asf";
    }

    public void updateBoard() {
        // calls getPieceAt and setPieceAt to change the Board instance
    }

    // overloading method for checkers move specifically?
    public void updateBoard(CheckersMove move) {
        // calls getPieceAt and setPieceAt
    }

    private Piece getPieceAt(int row, int column) {
        return this.grid[row][column];
    }

    private void setPieceAt(int row, int column, Piece piece) {
        this.grid[row][column] = piece;
    }

}
