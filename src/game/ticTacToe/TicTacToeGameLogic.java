package game.ticTacToe;

import game.IGameLogic;

public class TicTacToeGameLogic implements IGameLogic {

    public TicTacToeGameLogic(TicTacToeBoard board) {

    }

    @Override
    public boolean checkWin() {
        return false;
    }

    @Override
    public boolean checkDraw() {
        return false;
    }

    @Override
    public void updateBoard() {

    }

    @Override
    public boolean isValidMove(int row, int column) {
        return false;
    }
}
