package game.connect4;

import game.IGameLogic;

public class Connect4GameLogic implements IGameLogic {

    public Connect4GameLogic(Connect4Board board) {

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
    public boolean isValidMove() {
        return false;
    }
}
