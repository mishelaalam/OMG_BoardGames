package game;

import game.checkers.CheckersMove;

public interface IGameLogic {

    boolean checkWin(Player player);

    public boolean checkDraw();
    void updateBoard();
    void updateBoardCheckers(CheckersMove move);    // special case for checkers


    public boolean isValidMove(int row, int column);
    boolean isValidMoveCheckers(CheckersMove move); // special case for checkers
}
