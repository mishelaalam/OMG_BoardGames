package game;


/**
 * Interface for implementing the core logic of a game.
 *
 * <p>This interface defines the essential operations for managing and validating game
 * mechanics such as win/draw conditions, move validation, and board updates.</p>
 */
public interface IGameLogic {

    /**
     * Checks if the specified player has achieved a winning condition.
     *
     * @param player the player who just made a move
     * @return {@code true} if the player has won the game; {@code false} otherwise
     */
    boolean checkWin(Player player);

    /**
     * Checks if the game has resulted in a draw.
     *
     * @return {@code true} if the game is a draw; {@code false} otherwise
     */
    boolean checkDraw();

    /**
     * Updates the game board based on the move made by a player.
     *
     * <p>This method should internally call the relevant update function from the {@code Board} class.</p>
     *
     * @param move   the move to be applied to the board
     * @param player the player who made the move
     */
    void updateBoard(Move move, Player player); // was void updateBoard(int row, int column)

    /**
     * Validates whether a given move by the active player is allowed.
     *
     * <p>This should be called before {@link #updateBoard(Move, Player)}.</p>
     *
     * @param move         the move to validate
     * @param activePlayer the player attempting the move
     * @return {@code true} if the move is valid; {@code false} otherwise
     */
    boolean isValidMove(Move move, Player activePlayer);

}
