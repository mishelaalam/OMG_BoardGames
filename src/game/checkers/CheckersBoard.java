package game.checkers;

import game.*;

/**
 * Represents a specific board for a checkers game.
 */
public class CheckersBoard extends Board {

    // Constructor for CheckersBoard
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
    }

    /**
     * Updates the board based on a specific checkers move.
     * @param move move a CheckersMove containing the source and destination coordinates
     */
    @Override
    public void updateBoard(Move move, Piece piece) {
        CheckersMove checkersMove = (CheckersMove) move;

        int fromRow = checkersMove.getFromRow();
        int fromCol = checkersMove.getFromColumn();
        int toRow = checkersMove.getToRow();
        int toCol = checkersMove.getToColumn();

        setPieceAt(fromRow, fromCol, new NullPiece()); // delete original
        setPieceAt(toRow, toCol, piece);
    }

    @Override
    public int getRows() {
        return super.getRows();
    }

    @Override
    public int getCols() {
        return super.getCols();
    }


    @Override
    public String toString() {
        return super.toString();
    }




}
