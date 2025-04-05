package game.checkers;

import game.*;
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

    /**
     * Updates the board based on a specific checkers move.
     * @param move move a CheckersMove containing the source and destination coordinates
     */
    @Override
    public void updateBoard(Move move, Piece piece) {
        CheckersMove checkersMove = (CheckersMove) move;

        int originRow = checkersMove.getOriginRow();
        int originCol = checkersMove.getOriginColumn();
        int goalRow = checkersMove.getGoalRow();
        int goalCol = checkersMove.getGoalColumn();

        setPieceAt(originRow, originCol, new NullPiece()); // delete original
        setPieceAt(goalRow, goalCol, piece);
    }

    @Override
    public int getRows() {
        return super.getRows();
    }

    @Override
    public int getCols() {
        return super.getCols();
    }


//    @Override
//    public String toString() {
//        return super.toString();
//    }
//
    // Stub for currentlyMoving at the moment
//    public Player currentlyMoving() {
//        return new Player(new User("asad", "afdda", "3234", "234", "24234", 342, new ArrayList<>()), 1);
//    }
}
