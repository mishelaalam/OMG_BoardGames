package game;

import game.checkers.CheckersMove;

public abstract class Board {
    private final int rows; // Number of rows for the board
    private final int columns; // Number of columns for the board
    private Piece[][] grid;
    /**
     * Removes a user from the database
     * @param rows  for size of board
     * @param columns for size of board
     */
    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        for (int i = rows - 1; i >= 0; i--) {
            for (int j = columns - 1; j >=0; j--) {
                this.grid[i][j] = new NullPiece();
            }
        }
    }
    /**
     * get row count for the board
     *
     */
    public int getRows() {
        return this.rows;
    }

    /**
     * get column count for the board
     *
     */
    public int getCols() {
        return this.columns;
    }
    /**
     * get grid
     *
     */
    public Piece[][] getGrid() {return this.grid;}
    /**
     * set grid
     *
     */
    public void setGrid(Piece[][] grid1){
        grid = grid1;
    }

    @Override
    /**
     * prints as string for communication with multiplayer
     *
     */
    public String toString() {
        String output = "";
        for(Piece[] rowpieces: grid){
            for(Piece colpiece: rowpieces){
                output = output + colpiece.toString();
            }
            output = output + "\n";
        }
        return output;
    }
    /**
     * given the row and column for insert, updates board as long as valid (done in other classes)
     *
     */
    public void updateBoard(int row, int col, Player player) {
        return;
        /**
         * Actual code here, cant do because no player user exists
         *Piece piece = player.getPiece;
         * setPieceAt(row, col, piece);
         */
        //idk how this calls getPieceAt

    }

    // overloading method for checkers move specifically?
    public void updateBoard(CheckersMove move) {
        // calls getPieceAt and setPieceAt
    }

    public Piece getPieceAt(int row, int column) {
        return this.grid[row][column];
    }

    private void setPieceAt(int row, int column, Piece piece) {
        this.grid[row][column] = piece;
    }

    public Piece setPiece(int row, int column, Piece piece) {return this.grid[row][column];}


}
