package game;

public interface IGameLogic {

    
     boolean checkWin(Player player);

    public boolean checkDraw();

    public void updateBoard();

    public boolean isValidMove(int row, int column);
}
