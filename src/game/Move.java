package game;

/**
 * Represents a move in the game, defined by a target position on the board.
 *
 * <p>This class holds the destination row and column coordinates for a move made by a player.</p>
 */
public class Move {

    /** The row index where the move is intended to go. */
    private final int goalRow;

    /** The column index where the move is intended to go. */
    private final int goalColumn;

    /**
     * Constructs a new {@code Move} with the specified destination coordinates.
     *
     * @param goalRow     the row index of the target position
     * @param goalColumn  the column index of the target position
     */
    public Move (int goalRow, int goalColumn) {
        this.goalRow = goalRow;
        this.goalColumn = goalColumn;
    }


    /**
     * Returns the row index of the move's target position.
     *
     * @return the goal row
     */
    public int getGoalRow() {
        return goalRow;
    }


    /**
     * Returns the column index of the move's target position.
     *
     * @return the goal column
     */
    public int getGoalColumn() {
        return goalColumn;
    }
}
