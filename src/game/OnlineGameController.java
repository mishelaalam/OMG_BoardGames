package game;
import utilities.GameTimer;
import utilities.User;

public class OnlineGameController extends AbstractGameController {
    public OnlineGameController(User user1, User user2, int gameNo, int rows, int columns ) {
        super(user1, user2, gameNo, rows, columns);
    }


    /**
     * Starts a countdown timer for the current player's turn.
     */
    public void startTimerForCurrentPlayer() {
        // Create a new GameTimer for 60 seconds
        GameTimer timer = new GameTimer(60, false);

        // Start the timer. When time runs out, the lambda will execute.
        timer.start(() -> {
            switchPlayerTurn(); // Call method to switch player turn
        });
    }

    private void switchPlayerTurn() {
    }


}
