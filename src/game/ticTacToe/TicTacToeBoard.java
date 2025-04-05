package game.ticTacToe;

import game.Board;
import game.Piece;
import game.Player;
import game.NullPiece;

/**
 * The {@code TicTacToeBoard} class represents the game board for Tic Tac Toe.
 * It extends the {@code Board} class and is responsible for managing the state
 * of the Tic Tac Toe board. This includes initializing the board with empty
 * {@link NullPiece} objects and managing the board's size.
 *
 * <p>The board is represented by a grid of pieces, and in the case of Tic Tac Toe,
 * each piece is either owned by player 1 or player 2, or it is empty (represented
 * by a {@link NullPiece}).</p>
 */
public class TicTacToeBoard extends Board {

    /**
     * The {@code TicTacToeBoard} class represents the game board for Tic Tac Toe.
     * It extends the {@code Board} class and is responsible for managing the state
     * of the Tic Tac Toe board. This includes initializing the board with empty
     * {@link NullPiece} objects and managing the board's size.
     *
     * <p>The board is represented by a grid of pieces, and in the case of Tic Tac Toe,
     * each piece is either owned by player 1 or player 2, or it is empty (represented
     * by a {@link NullPiece}).</p>
     */
    public TicTacToeBoard(int rows, int columns) {
        super(rows, columns); // super handles NullPiece population
    }



}
