package game.checkers;

import game.Board;
import game.Piece;


public class CheckersBoard extends Board {
    // Constructor for CheckersBoard
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
    }


    public CheckersPiece getPieceAt(int row, int col){
        return null;
    }

    public CheckersPiece setPieceAt(CheckersPiece piece, int row, int col){
        return null;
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



    @Override
    public void updateBoard(CheckersMove move) {
        super.updateBoard();
    }

    @Override
    public String toString() {
        return super.toString();
    }




}
