package game.ticTacToe;

import game.IGameLogic;
import game.Player;
import game.*;


public class TicTacToeGameLogic implements IGameLogic {

    private TicTacToeBoard board;

    public TicTacToeGameLogic(TicTacToeBoard board) {
        this.board = board;
    }

    @Override
    public boolean checkWin(Player player) {
        return hasVerticalWin(player) ||
                hasHorizontalWin(player) ||
                hasLeftDiagonalWin(player) ||
                hasRightDiagonalWin(player);
    }

    private boolean hasVerticalWin(Player player) {
        int size = board.getRows();
        int playerNum = player.getPlayerNum();

        for (int col = 0; col < size; col++) {
            boolean win = true;
            for (int row = 0; row < size; row++) {
                if (board.getPiece(row, col).getPlayerNum() != playerNum) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private boolean hasHorizontalWin(Player player) {
        int size = board.getCols();
        int playerNum = player.getPlayerNum();

        for (int row = 0; row < size; row++) {
            boolean win = true;
            for (int col = 0; col < size; col++) {
                if (board.getPiece(row, col).getPlayerNum() != playerNum) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }
    private boolean hasLeftDiagonalWin(Player player) {
        int size = board.getRows();
        int playerNum = player.getPlayerNum();

        for (int i = 0; i < size; i++) {
            if (board.getPiece(i, i).getPlayerNum() != playerNum) {
                return false;
            }
        }
        return true;
    }

    private boolean hasRightDiagonalWin(Player player) {
        int size = board.getRows();
        int playerNum = player.getPlayerNum();

        for (int i = 0; i < size; i++) {
            if (board.getPiece(i, size - i - 1).getPlayerNum() != playerNum) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean checkDraw() {
        int rows = board.getRows();
        int cols = board.getCols();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board.getPiece(i, j) instanceof NullPiece) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void updateBoard() {
        // Optional implementation if you need to trigger visuals or refresh logic
    }

    @Override
    public boolean isValidMove(int row, int column) {
        if (row < 0 || row >= board.getRows() || column < 0 || column >= board.getCols()) {
            return false;
        }
        return board.getPiece(row, column) instanceof NullPiece;
    }
}
