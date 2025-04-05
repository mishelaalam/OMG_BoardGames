package game;

public interface IGameLogic {

    /**
     * Checks if there is a win after a move is made
     * @param player The player who just made a move that we check the win for
     * @return True if there is a win, False otherwise
     */
    boolean checkWin(Player player);

    /**
     * Checks if there is a draw after a move is made
     * @return True if there is a win, False otherwise
     */
    boolean checkDraw();

    /**
     * Updates the board after a player has made a move
     * This method would call the updateBoard method from Board class
     *
     * @param move The move made and is to be reflected on the board
     * @param player The player who made the move
     */
    void updateBoard(Move move, Player player); // was void updateBoard(int row, int column)

    /**
     * Checks if a move the user wants to make is valid before reflecting it on the board (called before calling updateBoard)
     * @param move The move we want to check if it is valid
     * @param activePlayer The player that has just made the move
     * @return True if the move is valid, False otherwise
     */
    boolean isValidMove(Move move, Player activePlayer);

}
