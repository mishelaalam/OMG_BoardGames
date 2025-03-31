package game;
import utilities.GameTimer;
import utilities.User;

public class OnlineGameController extends AbstractGameController {
    /**
     * Constructor for a game controller of an online game that involves 2 users
     * @param user1 The first user in the match
     * @param user2 The second user in the match
     * @param gameNo The number equivalent to the game chosen (tictactoe = 0, connect4 = 1, checkers = 2)
     * @param rows The row count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     * @param columns The column count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     */
    public OnlineGameController(User user1, User user2, int gameNo, int rows, int columns ) {
        super(user1, user2, gameNo, rows, columns);
    }

}
