package game.checkers;

import game.Board;
import game.Piece;

/**
 * Represents a specific board for a checkers game.
 */
public class CheckersBoard extends Board {


    private String type;


    // Constructor for CheckersBoard
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
        this.type = "Checkers";
    }


    /**
     * Updates the board based on a specific checkers move.
     * @param move move a CheckersMove containing the source and destination coordinates
     */
    @Override
    public void updateBoardCheckers(CheckersMove move) {
        int fromRow = move.getFromRow();
        int fromCol = move.getFromColumn();
        int toRow = move.getToRow();
        int toCol = move.getToColumn();

        Piece movingPiece = getPieceAt(fromRow, fromCol);
        setPieceAt(fromRow, fromCol, null); // delete original
        setPieceAt(toRow, toCol, movingPiece);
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
