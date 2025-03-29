package game;

public interface IGameLogic {
    public boolean checkWin();

    public boolean checkDraw();

    public void updateBoard();

    public boolean isValidMove();
}
