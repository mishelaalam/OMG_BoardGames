package game;

import utilities.User;

/**
 * Controller class for managing a local (single-device) game.
 *
 * <p>In a local game, both players are represented by the same {@link User} object,
 * allowing one user to play both sides (e.g., pass-and-play style).</p>
 */
public class LocalGameController extends AbstractGameController{


    /**
     * Constructs a {@code LocalGameController} for a local (offline) game.
     *
     * @param user      the user playing both sides of the game
     * @param gameType  the type of game (e.g., TICTACTOE = 0, CONNECT4 = 1, CHECKERS = 2)
     * @param rows      the number of rows on the game board
     *                  (e.g., 3 for Tic Tac Toe, 8 for Checkers; customizable for Connect Four)
     * @param columns   the number of columns on the game board
     *                  (e.g., 3 for Tic Tac Toe, 8 for Checkers; customizable for Connect Four)
     */
    public LocalGameController(User user, GameType gameType, int rows, int columns) {
        super(user, user, gameType, rows, columns); // Links 2 players to the same user
    }

    /**
     * Displays a game-related message to the user.
     *
     * <p>Should be implemented to display messages such as game results or notifications.
     * Note: Consider clarifying whether to show the player or the user in win/loss messages.</p>
     *
     * @param message the message to be displayed
     */
    @Override
    public void displayMessage(String message) {
        // prints the PLAYER who won not the user ?
    }

    /**
     * Retrieves the next move from the GUI.
     *
     * @return a dummy move (currently returns new Move(3, 43))
     */
    @Override
    public Move getMoveFromGUI() {
        return new Move(3,43);
    }

    /**
     * Ends the current game session.
     *
     * <p>This method should handle logic such as freezing the UI,
     * stopping timers, and disabling further input. Currently unimplemented.</p>
     */
    @Override
    public void endGame() {
        // implement game-ending logics (when timer stops, everything freezes -> NO RETURNING stats for winning player, disable inputs)
    }

}
