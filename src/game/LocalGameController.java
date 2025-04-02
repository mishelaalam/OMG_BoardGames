package game;

import utilities.User;

public class LocalGameController extends AbstractGameController{

    /**
     * Constructor for a game controller of a local game
     * @param user The user that is in the local game
     * @param gameType The game enum equivalent for the game chosen (tictactoe = 0, connect4 = 1, checkers = 2)
     * @param rows The row count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     * @param columns The column count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     */
    public LocalGameController(User user, GameType gameType, int rows, int columns) {
        super(user, user, gameType, rows, columns); // Links 2 players to the same user
    }

    @Override
    public void displayMessage(String message) {
        // prints the PLAYER who won not the user ?
    }

    @Override
    public int[] getMoveFromGUI() {
        return new int[]{1, 1};
    }

    @Override
    public void endGame() {
        // implement game-ending logics (when timer stops, everything freezes -> NO RETURNING stats for winning player, disable inputs)
    }

}
