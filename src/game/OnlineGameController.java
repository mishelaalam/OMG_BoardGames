package game;
import utilities.GameTimer;
import utilities.User;

public class OnlineGameController extends AbstractGameController {
    /**
     * Constructor for a game controller of an online game that involves 2 users
     * @param user1 The first user in the match
     * @param user2 The second user in the match
     * @param gameType The game enum equivalent for the game chosen (tictactoe = TICTACTOE, connect4 = CONNECT4, checkers = CHECKERS)
     * @param rows The row count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     * @param columns The column count for the game board (customizable for connect4) 3 for tictactoe, 8 for checkers
     */
    public OnlineGameController(User user1, User user2, Game gameType, int rows, int columns ) {
        super(user1, user2, gameType, rows, columns);
    }

    // changing to
    //public OnlineGameController(Match match, int rows, int columns) {
    //  Game gameType = match.getGame;
    //  super(match.getUser1, match.getUser2, gameType, rows, columns);
    //}

}
