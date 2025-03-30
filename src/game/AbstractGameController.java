package game;

import game.checkers.CheckersBoard;
import game.checkers.CheckersGameLogic;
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

    private GameTimer gameTimer1;

    private GameTimer gameTimer2;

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
        this.player1 = new Player(user1);
        this.player2 = new Player(user2);

        // Set up an initial timer for each player
        this.gameTimer1 = new GameTimer(300, false);
        this.gameTimer2 = new GameTimer(300, false);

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

    public void switchTurn() {
        if (player1.isTurn()) {
            player2.setTurn();
        }
    }

    public void progressGame() {
        // if timer of one of the user runs out -> setWin of the other player and break

    }
}
