package game.connect4;

import game.IGameLogic;
import game.NullPiece;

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

    @Override
    public boolean isValidMove(int row, int column) {

        return false;
    }
}
