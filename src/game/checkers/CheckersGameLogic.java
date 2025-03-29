package game.checkers;

import game.IGameLogic;

public class CheckersGameLogic implements IGameLogic {

    public CheckersGameLogic(CheckersBoard board) {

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
