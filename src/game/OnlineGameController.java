package game;
import game.checkers.CheckersBoard;
import game.checkers.CheckersGameLogic;
import game.checkers.CheckersMove;
import game.connect4.Connect4Board;
import game.connect4.Connect4GameLogic;
import game.ticTacToe.TicTacToeBoard;
import game.ticTacToe.TicTacToeGameLogic;
import matchmaking.Match;
import networking.Client;
import networking.Server;
import utilities.User;

/**
 * Controller class for managing an online game between two users.
 * This controller handles game logic for online multiplayer matches, including games
 * like Tic Tac Toe, Connect Four, and Checkers.
 */
public class OnlineGameController extends AbstractGameController {

    private final Server server;
    /**
     * The type of game being played (e.g., TICTACTOE, CONNECT4, CHECKERS).
     */
    private GameType gameType;

    // delete this constructor after changing match to return game.GameType instead of matchmaking.GameType
    public OnlineGameController(User user1, User user2, GameType gameType, int rows, int columns, Server server) {
        super(user1, user2, gameType, rows, columns);
        this.server = server;
    }
    @Override
    public void progressGame() {
        while (true) {
            Player currentPlayer = player1;
            Player notcurrentPlayer = player2;
            if (player2.isTurn()) {
                currentPlayer = player2;
                notcurrentPlayer = player1;

            }
            startTimerForCurrentPlayer(currentPlayer);

            // Get input from GUI get row, and column?
            Move move = getMoveFromGUI();
            while (move == null) {
                move = getMoveFromGUI(); // If no move is provided, wait for input
            }

            while (!gameLogic.isValidMove(move, currentPlayer)) {
                displayMessage("Invalid move. Try again!"); // Feedback for invalid move
                move = getMoveFromGUI();
            }

            // Make the move and update the actual board instance
            gameLogic.updateBoard(move, currentPlayer);

            // Update the board on the GUI
            updateGameGUI();

            // Check for win or draw
            if (gameLogic.checkWin(currentPlayer)) {
                currentPlayer.setWin();
                displayMessage(currentPlayer.getUsername() + " wins!");
                endGame();
                break;

            } else if (gameLogic.checkDraw()) {
                displayMessage("It's a draw!");
                endGame();
                break;
            }

            // Handle Checkers' capturing and promotion rules
            if (gameLogic instanceof CheckersGameLogic checkersGameLogic) {
                CheckersMove checkersMove = (CheckersMove) move;

                // Check if the move resulted in a promotion
                if (checkersMove.getGoalRow() == 0 || checkersMove.getGoalRow() == 7) {
                    switchTurn(); // Forced switch if promotion happens
                    continue;
                }

                // Allow another move if additional capture is available
                if (checkersGameLogic.checkCaptureIsAvailable(checkersMove)) {
                    continue;
                }
            }
            server.receiveClient();
            // Switch turn and continue game
            for(Client clients: server.getClients()){
                if(clients.getPort() == notcurrentPlayer.getUser().getPort()){
                    Client client = clients;
                    server.sendClient(client, client.getData());
                    break;
                }
            }
            switchTurn();
        }

    }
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


