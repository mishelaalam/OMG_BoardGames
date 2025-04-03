package game.checkers;

import game.Board;
import game.NullPiece;
import game.Piece;
import game.Player;
import utilities.User;

import java.util.ArrayList;

/**
 * Represents a specific board for a checkers game.
 */
public class CheckersBoard extends Board {

    // Constructor for CheckersBoard
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
    }


    @Override
    public void updateBoard(int row, int column) {
        setPieceAt(row, column, new NullPiece());
    }
    /**
     * Updates the board based on a specific checkers move.
     * @param move move a CheckersMove containing the source and destination coordinates
     */
    public void updateBoardCheckers(CheckersMove move) {
        int fromRow = move.getFromRow();
        int fromCol = move.getFromColumn();
        int toRow = move.getToRow();
        int toCol = move.getToColumn();

        Piece movingPiece = getPieceAt(fromRow, fromCol);
        setPieceAt(toRow, toCol, movingPiece);

        updateBoard(fromRow, fromCol);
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



    // Stub for currentlyMoving at the moment
    public Player currentlyMoving() {
        return new Player(new User("asad", "afdda", "3234", "234", "24234", 342, new ArrayList<>()));
    }
}
