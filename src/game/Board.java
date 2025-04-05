package game;

/**
 * Abstract class representing a game board with a grid structure.
 *
 * <p>This class defines the essential operations for managing and updating
 * a game board, including retrieving and setting pieces, updating the board,
 * and displaying the board state.</p>
 */
public abstract class Board {
    private final int rows; // Number of rows for the board
    private final int columns; // Number of columns for the board
    private final Piece[][] grid; // 2D array of pieces representing the board

    /**
     * Constructs a new {@code Board} with the specified number of rows and columns.
     * Initializes the board grid with {@link NullPiece} objects to represent empty spaces.
     *
     * @param rows The number of rows for the board
     * @param columns The number of columns for the board
     */
    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Piece[rows][columns];
        for (int i = rows - 1; i >= 0; i--) {
            for (int j = columns - 1; j >=0; j--) {
                this.grid[i][j] = new NullPiece();
            }
        }
    }

    /**
     * Returns the number of rows on the board.
     *
     * @return The number of rows
     */
    public int getRows() {
        return this.rows;
    }

    /**
     * Returns the number of columns on the board.
     *
     * @return The number of columns
     */
    public int getCols() {
        return this.columns;
    }

    /**
     * Returns a string representation of the board, where each piece is represented
     * by its string form. Each row is separated by a newline character.
     *
     * <p>This method id useful for debugging or displaying the board state in
     * the graphical interface.</p>
     *
     * @return A string representation of the board
     */
    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                output.append(getPieceAt(i, j).toString());
            }
            output.append("\n");
        }
        return output.toString();
    }

    /**
     * Updates the board by setting the given piece at the specified position
     * determined by the provided move.
     *
     * <p>This method will modify the board grid to reflect the player's move by
     * placing the piece at the new coordinates specified in the {@code move} object.</p>
     *
     * @param move The move made by the player, containing the destination coordinates
     * @param piece The piece to be moved to the new position
     */
    public void updateBoard(Move move, Piece piece) {
        setPieceAt(move.getGoalRow(), move.getGoalColumn(), piece);
    }

    /**
     * Retrieves the piece at the specified position on the board.
     *
     * <p>This method allows you to access the piece located at a given row and column
     * on the board.</p>
     *
     * @param row The row coordinate of the piece to retrieve
     * @param column The column coordinate of the piece to retrieve
     * @return The piece at the specified position
     */
    public Piece getPieceAt(int row, int column) {
        return this.grid[row][column];
    }


    /**
     * Sets the specified piece at the given position on the board.
     *
     * <p>This method updates the board by placing the specified {@code piece} at the
     * given {@code row} and {@code column} coordinates.</p>
     *
     * @param row The row coordinate where the piece should be placed
     * @param column The column coordinate where the piece should be placed
     * @param piece The piece to set at the specified position
     */
    public void setPieceAt(int row, int column, Piece piece) {
        this.grid[row][column] = piece;
    }

}
