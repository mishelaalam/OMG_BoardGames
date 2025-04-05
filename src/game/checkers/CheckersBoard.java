package game.checkers;

import game.*;
import utilities.User;

import java.util.ArrayList;


/**
 * Represents a specific board for a checkers game.
 * Inherits from the Board class and provides methods to update the board
 * and retrieve the number of rows and columns.
 */
public class CheckersBoard extends Board {

    /**
     * Constructor for CheckersBoard.
     * Initializes the board with the specified number of rows and columns.
     *
     * @param rows The number of rows on the board.
     * @param columns The number of columns on the board.
     */
    public CheckersBoard(int rows, int columns) {
        super(rows, columns);
    }

    /**
     * Updates the board by moving a piece from the origin position to the goal position.
     * Sets the origin position to a NullPiece and places the given piece at the goal position.
     *
     * @param move The move to be made, containing the origin and goal positions.
     * @param piece The piece to be placed at the goal position after the move.
     */
    @Override
    public void updateBoard(Move move, Piece piece) {
        CheckersMove checkersMove = (CheckersMove) move;

        int originRow = checkersMove.getOriginRow();
        int originCol = checkersMove.getOriginColumn();
        int goalRow = checkersMove.getGoalRow();
        int goalCol = checkersMove.getGoalColumn();

        setPieceAt(originRow, originCol, new NullPiece()); // Remove the piece from the origin position and place a NullPiece

        setPieceAt(goalRow, goalCol, piece); // Place the piece at the goal position
    }

    /**
     * Returns the number of rows in the checkers board.
     *
     * @return The number of rows in the board.
     */
    @Override
    public int getRows() {
        return super.getRows();
    }

    /**
     * Returns the number of columns in the checkers board.
     *
     * @return The number of columns in the board.
     */
    @Override
    public int getCols() {
        return super.getCols();
    }


//    @Override
//    public String toString() {
//        return super.toString();
//    }
//

}
