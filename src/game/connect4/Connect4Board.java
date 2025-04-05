package game.connect4;

import game.Board;


/**
 * The {@code Connect4Board} class represents the game board for Connect 4.
 * It extends the {@code Board} class and is responsible for managing the state
 * of the Connect 4 board. This includes initializing the board with empty spaces
 * (represented by {@link game.NullPiece}) and managing the board's size.
 *
 * <p>The board is represented by a grid of pieces, and in the case of Connect 4,
 * each piece is either owned by player 1 or player 2, or it is empty (represented
 * by a {@link game.NullPiece}).</p>
 */
public class Connect4Board extends Board {


    /**
     * Creates a new instance of the Connect 4 board.
     * This constructor initializes the board with the specified number of rows and columns.
     * It calls the superclass constructor to handle the initialization of the grid, which
     * will be populated with {@link game.NullPiece} objects.
     *
     * @param rows The number of rows for the Connect 4 board (typically 6)
     * @param columns The number of columns for the Connect 4 board (typically 7)
     */
    public Connect4Board(int rows, int columns) {
        super(rows, columns);
    }
}
