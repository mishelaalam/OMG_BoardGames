package game;
import matchmaking.Match;
import utilities.User;

/**
 * Controller class for managing an online game between two users.
 * This controller handles game logic for online multiplayer matches, including games
 * like Tic Tac Toe, Connect Four, and Checkers.
 */
public class OnlineGameController extends AbstractGameController {

    /** The type of game being played (e.g., TICTACTOE, CONNECT4, CHECKERS). */
    private GameType gameType;

    // delete this constructor after changing match to return game.GameType instead of matchmaking.GameType
    public OnlineGameController(User user1, User user2, GameType gameType, int rows, int columns) {
        super(user1, user2, gameType, rows, columns);
    }

//    /**
//     * Constructs an {@code OnlineGameController} for a game between two users.
//     *
//     * @param match   The match object containing user details and selected game type
//     * @param rows    The number of rows for the game board
//     *                (e.g., 3 for Tic Tac Toe, 8 for Checkers, customizable for Connect 4)
//     * @param columns The number of columns for the game board
//     *                (e.g., 3 for Tic Tac Toe, 8 for Checkers, customizable for Connect 4)
//     */
//    public OnlineGameController(Match match, int rows, int columns) {
//        super(match.getUser1(), match.getUser2(), match.getGameType(), rows, columns);
//    }

}
