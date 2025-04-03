package game;

import game.checkers.CheckersMove;

public interface IGameLogic {

    boolean checkWin(Player player);

    public boolean checkDraw();
    void updateBoard();

    public boolean isValidMove(int row, int column);

}
