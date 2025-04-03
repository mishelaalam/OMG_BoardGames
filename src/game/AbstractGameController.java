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

public abstract class AbstractGameController {
    private Player player1;

    private Player player2;

    private IGameLogic gameLogic;

    private Board board;

    /**
     * Creates an instance of the game controller that controls the progression of a game and tracks game state.
     * First created when 1) a match has been found, or 2) a user has chosen to play a local game.
     * This constructor (or an inheritor) is called inside the class HelloController (?) when receiving the input of a selected game.
     *
     * @param user1 First user that takes part in the game
     * @param user2 Second user that takes part in the game
     * @param gameNo The number corresponding to the game selected
     * @param rows Number of rows for the game board (Useful for connect 4 for board customization), 3 for Tic Tac Toe, 8 for Checkers.
     * @param columns Number of columns for the game board (Useful for connect 4 for board customization), 3 for Tic Tac Toe, 8 for Checkers.
     */

    public AbstractGameController(User user1, User user2, int gameNo, int rows, int columns) {

        // Link the users received to two player instances
        // Randomly assign playerNum to each player
        if (Math.random() < 0.5) {
            this.player1 = new Player(user1, 1);
            this.player2 = new Player(user2, 2);
        } else {
            this.player1 = new Player(user2, 1);
            this.player2 = new Player(user1, 2);
        }

        initializeGame(gameNo, rows, columns);
    }

    /**
     * Helper method to generate the gameLogic and Board instances of the game
     * @param gameNo The game number of the selected game (Tic Tac Toe = 0, Connect4 = 1, Checkers = 2)
     * @param rows Number of rows for the game board (Useful for connect 4 for board customization), 3 for Tic Tac Toe, 8 for Checkers.
     * @param columns Number of columns for the game board (Useful for connect 4 for board customization), 3 for Tic Tac Toe, 8 for Checkers.
     */

    // TODO: CREATE THE GUI FOR THE GENERATED GAME AFTER THE CONSTRUCTOR IS CALLED (INSIDE OF THE GUI FILE)
    private void initializeGame(int gameNo, int rows, int columns) {
        if (gameNo == 0) {
            this.board = new TicTacToeBoard(3, 3);
            this.gameLogic = new TicTacToeGameLogic((TicTacToeBoard) board);
        } else if (gameNo == 1) {
            this.board = new Connect4Board(rows, columns);
            this.gameLogic = new Connect4GameLogic((Connect4Board) board);
        } else {
            this.board = new CheckersBoard(8, 8);
            this.gameLogic = new CheckersGameLogic((CheckersBoard) board);
        }
    }


    /**
     * Returns the game that is in progress
     * @return The Game enum value equivalent to the current game
     */
    private Game getGameInProgress() {
        if (this.gameLogic instanceof CheckersGameLogic) {
            return Game.CHECKERS;
        } else if (this.gameLogic instanceof Connect4GameLogic) {
            return Game.CONNECT4;
        }
        return  Game.TICTACTOE;
    }

    /**
     * Switch turn to the player who is not currently in turn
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
     * Method responsible for running the game
     * Stops only when a player has won or the timer of the current player runs out
     */
    public void progressGame() {
        while (true) {
            Player currentPlayer = player1;
            if (player2.isTurn()) {
                currentPlayer = player2;
            }
            startTimerForCurrentPlayer(currentPlayer);

            // Get input from GUI get row, and column?
            int[] move = getMoveFromGUI();
            while (move == null) {
                move = getMoveFromGUI(); // If no move is provided, wait for input
            }

            int row = move[0];
            int column = move[1];

            if (!(gameLogic instanceof CheckersGameLogic checkersGameLogic)) {
                while (!gameLogic.isValidMove(row, column)) {
                    displayMessage("Invalid move. Try again!"); // Feedback for invalid move
                    move = getMoveFromGUI();
                    row = move[0];
                    column = move[1];
                }
            } else {
                int fromRow = move[0];
                int fromColumn = move[1];
                int toRow = move[2];
                int toColumn = move[3];
                CheckersMove checkersMove= new CheckersMove(fromRow, fromColumn, toRow, toColumn);
                while (!checkersGameLogic.isValidMove(checkersMove)) {
                    displayMessage("Invalid move. Try again!");
                    move = getMoveFromGUI();
                    fromRow = move[0];
                    fromColumn = move[1];
                    toRow = move[2];
                    toColumn = move[3];
                }
            }

            // Make the move and update the actual board instance
            gameLogic.updateBoard();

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

            // Switch turn and continue game
            switchTurn();
        }

    }


    /**
     * Starts a countdown timer for the current player's turn.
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
     * Helper method to get new move from GUI PLACEHOLDER FOR NOW
     * @return The coordinates of the new move
     */
    public int[] getMoveFromGUI() {
        return new int[]{0,0}; // placeholder
        // TODO: implement how to reject inputs from the wrong player?
    }

    /**
     * Method to display message onto the GUI
     * @param message The string message
     */
    public void displayMessage(String message) {
        // implement GUI feedback mechanism
    }

    /**
     * Method to update the board game GUI
     */
    public void updateGameGUI() {
        // implement GUI board update
    }

    /**
     * Method to involve everything that happens when a game ends & update GUI when game ends
     */
    public void endGame() {
        // implement game-ending logics (when timer stops, everything freezes, update winning/ drawing screen -> return stats for winning player, disable inputs)
    }

}
