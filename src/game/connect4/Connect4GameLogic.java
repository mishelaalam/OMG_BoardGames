package game.connect4;

import game.IGameLogic;
import game.NullPiece;
import game.Piece;

public class Connect4GameLogic implements IGameLogic {

    private Connect4Board board;

    public Connect4GameLogic(Connect4Board board) {
        this.board = board;
    }


    @Override
    public boolean checkWin() {
        return false;
    }

    /**
     * Checks if the highest row is empty, if not the game continues
     * @return True if highest row is empty, False otherwise
     */
    @Override
    public boolean checkDraw() {
        for (int j = 0; j < board.getCols(); j++) {
            if (board.getPieceAt(board.getRows() -1, j) instanceof NullPiece) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void updateBoard() {

    }


    /**
     * Check if the desired tile is an empty spot by checking if the piece at that coordinates is a NullPiece
     * @param row The row of the desired move
     * @param column The column of the desired move
     * @return True if it is a valid move, False otherwise
     */
    @Override
    public boolean isValidMove(int row, int column) {
        Piece piece = board.getPieceAt(row, column);
        return piece instanceof NullPiece;
    }
}
