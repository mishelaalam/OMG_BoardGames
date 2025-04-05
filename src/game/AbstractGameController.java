package game;

import game.checkers.CheckersBoard;
import game.checkers.CheckersGameLogic;
import game.checkers.CheckersMove;
import game.connect4.Connect4Board;
import game.connect4.Connect4GameLogic;
import game.ticTacToe.TicTacToeBoard;
import game.ticTacToe.TicTacToeGameLogic;
import utilities.GameTimer;
import utilities.User;

/**
 * The {@code AbstractGameController} class controls the flow of the game, including managing players,
 * game logic, and the game board. It handles game progression, turn switching, move validation, and
 * win/draw detection, and it communicates with the GUI for updates.
 *
 * <p>This class is abstract and serves as the base for different types of games (e.g., Tic Tac Toe,
 * Checkers, Connect 4). Specific game logic and board implementations are initialized in the
 * constructor based on the selected game type.</p>
 */
public abstract class AbstractGameController {
    private Player player1;

    private Player player2;

    private IGameLogic gameLogic;

    private Board board;

    /**
     * Creates an instance of the game controller that controls the progression of a game and tracks game state.
     * This constructor is invoked when a match has been found or when a user has chosen to play a local game.
     * It initializes players and the corresponding game logic and board for the selected game type.
     *
     * @param user1 First user that takes part in the game
     * @param user2 Second user that takes part in the game
     * @param gameType The game enum corresponding to the selected game
     * @param rows Number of rows for the game board (e.g., 3 for Tic Tac Toe, 8 for Checkers)
     * @param columns Number of columns for the game board (e.g., 3 for Tic Tac Toe, 8 for Checkers)
     */
    public AbstractGameController(User user1, User user2, GameType gameType, int rows, int columns) {

        // Link the users received to two player instances
        // Randomly assign playerNum to each player
        if (Math.random() < 0.5) {
            this.player1 = new Player(user1, 1);
            this.player2 = new Player(user2, 2);
        } else {
            this.player1 = new Player(user2, 1);
            this.player2 = new Player(user1, 2);
        }

        initializeGame(gameType, rows, columns);
    }

    /**
     * Helper method to generate the game logic and board instances based on the selected game type.
     *
     * @param gameType The game enum corresponding to the selected game (e.g., TICTACTOE, CONNECT4, CHECKERS)
     * @param rows Number of rows for the game board
     * @param columns Number of columns for the game board
     */
    // TODO: CREATE THE GUI FOR THE GENERATED GAME AFTER THE CONSTRUCTOR IS CALLED (INSIDE OF THE GUI FILE)
    private void initializeGame(GameType gameType, int rows, int columns) {
        if (gameType == GameType.TICTACTOE) {
            this.board = new TicTacToeBoard(3, 3);
            this.gameLogic = new TicTacToeGameLogic((TicTacToeBoard) board);
        } else if (gameType == GameType.CONNECT4) {
            this.board = new Connect4Board(rows, columns);
            this.gameLogic = new Connect4GameLogic((Connect4Board) board);
        } else {
            this.board = new CheckersBoard(8, 8);
            this.gameLogic = new CheckersGameLogic((CheckersBoard) board);
        }
    }


    /**
     * Returns the current game type in progress based on the game logic instance.
     *
     * @return The enum value of the game currently in progress (e.g., TICTACTOE, CONNECT4, CHECKERS)
     */
    private GameType getGameInProgress() {
        if (this.gameLogic instanceof CheckersGameLogic) {
            return GameType.CHECKERS;
        } else if (this.gameLogic instanceof Connect4GameLogic) {
            return GameType.CONNECT4;
        }
        return  GameType.TICTACTOE;
    }

    /**
     * Switches the turn to the player who is not currently in turn.
     * This method ensures that the turn alternates between player1 and player2.
     */
    public void switchTurn() {
        if (player1.isTurn()) {
            player2.setTurn(true);
            player1.setTurn(false);
        } else {
            player1.setTurn(true);
            player2.setTurn(false);
        }
    }

    /**
     * Runs the game until a player wins or the timer runs out.
     * Handles the game flow, including turn switching, move validation, and checking for win or draw conditions.
     */
    public void progressGame() {
        while (true) {
            Player currentPlayer = player1;
            if (player2.isTurn()) {
                currentPlayer = player2;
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

            // Switch turn and continue game
            switchTurn();
        }

    }

    /**
     * Starts a countdown timer for the current player's turn.
     * If the timer runs out, the other player is declared the winner.
     *
     * @param player The player whose turn is being timed
     */
    public void startTimerForCurrentPlayer(Player player) {

        // Create a new GameTimer for 5 minutes
        GameTimer timer = new GameTimer(300, false);

        // Start the timer. When time runs out set the other player as the winner
        timer.start(() -> {
            if (player == player1) {
                player2.setWin();
            } else {
                player1.setWin();
            }
            // TODO: STOP THE GAME ON THE GUI!!!!
            endGame();
        });
    }

    /**
     * Helper method to get a new move from the GUI.
     *
     * @return The coordinates of the new move
     */
    public Move getMoveFromGUI() {
        return new Move(2,2);// placeholder
        // TODO: implement how to reject inputs from the wrong player?
    }

    /**
     * Displays a message to the user via the GUI.
     *
     * @param message The message to display
     */
    public void displayMessage(String message) {
        // implement GUI feedback mechanism
    }

    /**
     * Updates the game board on the GUI.
     * This method should handle the logic for refreshing or updating the displayed board.
     */
    public void updateGameGUI() {
        // implement GUI board update
    }

    /**
     * Ends the game and performs necessary cleanup.
     * This method stops the game, updates the GUI, and displays the result (win or draw).
     */
    public void endGame() {
        // implement game-ending logics (when timer stops, everything freezes, update winning/ drawing screen -> return stats for winning player, disable inputs)
    }

}
