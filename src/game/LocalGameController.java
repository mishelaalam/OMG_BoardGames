package game;

import utilities.User;

public class LocalGameController extends AbstractGameController{
    public LocalGameController(User user, int gameNo, int rows, int columns) {
        super(user, user, gameNo, rows, columns); // Links 2 players to the same user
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
