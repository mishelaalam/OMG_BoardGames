package game.checkers;

import game.Board;
import game.Piece;


public class CheckersBoard extends Board {
    // Constructor for CheckersBoard
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
    }

    /**
     * Returns the number of rows in this checkers board.
     * @return the number of rows
     */
    public int getRows(){

    }

    /**
     * Returns the number of columns in this checkers board.
     * @return the number of columns
     */
    public int getColumns(){

    }

    /**
     * Retrieves the piece located at the specified row and column
     * @param row
     * @param column
     * @return
     */
    public Piece getPieceAt(int row, int column){

    }

    /**
     * Sets a piece at the specified position on the board.
     * @param row
     * @param column
     * @param piece
     */
    public void setPiece(int row, int column, Piece piece){

    }

    @Override
    public void updateBoard(CheckersMove move) {
        super.updateBoard();
    }

    @Override
    public String toString() {
        return super.toString();
    }



}
