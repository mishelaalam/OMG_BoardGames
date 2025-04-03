package game;

public interface IGameLogic {
    
    boolean checkWin(Player player);

    public boolean checkDraw();

    public void updateBoard(Move move, Player player);

    public boolean isValidMove(Move move);

}
