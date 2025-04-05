package game.ticTacToe; // Package declaration for Tic-Tac-Toe game logic

import game.IGameLogic; // Importing interface for game logic
import game.Player; // Importing Player class
import game.*; // Importing all classes from the game package
import game.Move;

/**
 * TicTacToeGameLogic handles the game rules and win conditions for Tic-Tac-Toe.
 */
public class TicTacToeGameLogic implements IGameLogic {

    private final TicTacToeBoard board; // The game board used to track moves

    /**
     * Constructor initializes the game logic with a given board.
     * @param board The Tic-Tac-Toe board.
     */
    public TicTacToeGameLogic(TicTacToeBoard board) {
        this.board = board;
    }

    /**
     * Checks if a given player has won the game.
     * A win occurs if the player has a full row, column, or diagonal.
     * @param player The player to check.
     * @return true if the player has won, false otherwise.
     */
    @Override
    public boolean checkWin(Player player) {
        return hasVerticalWin(player) ||
                hasHorizontalWin(player) ||
                hasLeftDiagonalWin(player) ||
                hasRightDiagonalWin(player);
    }

    /**
     * Checks if the player has won by completing a vertical column.
     * @param player The player to check.
     * @return true if the player has a vertical win, false otherwise.
     */
    private boolean hasVerticalWin(Player player) {
        int size = board.getRows(); // Board size (assumed square board)
        int playerNum = player.getPlayerNum();

        for (int col = 0; col < size; col++) { // Iterate over columns
            boolean win = true;
            for (int row = 0; row < size; row++) { // Check all rows in the column
                if (board.getPieceAt(row, col).getPlayerNum() != playerNum) {
                    win = false; // If any cell is not the player's, no win
                    break;
                }
            }
            if (win) return true; // If a full column matches, return true
        }
        return false; // No vertical win found
    }

    /**
     * Checks if the player has won by completing a horizontal row.
     * @param player The player to check.
     * @return true if the player has a horizontal win, false otherwise.
     */
    private boolean hasHorizontalWin(Player player) {
        int size = board.getCols(); // Board size
        int playerNum = player.getPlayerNum();

        for (int row = 0; row < size; row++) { // Iterate over rows
            boolean win = true;
            for (int col = 0; col < size; col++) { // Check all columns in the row
                if (board.getPieceAt(row, col).getPlayerNum() != playerNum) {
                    win = false; // If any cell is not the player's, no win
                    break;
                }
            }
            if (win) return true; // If a full row matches, return true
        }
        return false; // No horizontal win found
    }

    /**
     * Checks if the player has won by completing the left diagonal (\ direction).
     * @param player The player to check.
     * @return true if the player has a left diagonal win, false otherwise.
     */
    private boolean hasLeftDiagonalWin(Player player) {
        int size = board.getRows(); // Board size
        int playerNum = player.getPlayerNum();

        for (int i = 0; i < size; i++) { // Iterate diagonally from top-left to bottom-right
            if (board.getPieceAt(i, i).getPlayerNum() != playerNum) {
                return false; // If any cell doesn't match, no win
            }
        }
        return true; // If all diagonal cells match, return true
    }

    /**
     * Checks if the player has won by completing the right diagonal (/ direction).
     * @param player The player to check.
     * @return true if the player has a right diagonal win, false otherwise.
     */
    private boolean hasRightDiagonalWin(Player player) {
        int size = board.getRows(); // Board size
        int playerNum = player.getPlayerNum();

        for (int i = 0; i < size; i++) { // Iterate diagonally from top-right to bottom-left
            if (board.getPieceAt(i, size - i - 1).getPlayerNum() != playerNum) {
                return false; // If any cell doesn't match, no win
            }
        }
        return true; // If all diagonal cells match, return true
    }

    /**
     * Checks if the game is a draw (i.e., no empty cells and no winner).
     * @return true if the game is a draw, false otherwise.
     */
    @Override
    public boolean checkDraw() {
        int rows = board.getRows();
        int cols = board.getCols();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board.getPieceAt(i, j) instanceof NullPiece) { // If any cell is empty, not a draw
                    return false;
                }
            }
        }
        return true; // If no empty cells are found, it's a draw
    }

    /**
     * Updates the board state after a move is made
     * @param move The move that has just been made
     * @param player The player that made the move
     */
    @Override
    public void updateBoard(Move move, Player player) {
        TicTacToePiece piece = new TicTacToePiece(player, player.getPlayerNum());
        board.updateBoard(move,piece);
    }

    /**
     * Checks if a move is valid (i.e., within bounds and on an empty cell).
     * @param move The move made to be checked
     * @return true if the move is valid, false otherwise.
     */
    @Override
    public boolean isValidMove(Move move, Player activePlayer) {
        int row = move.getGoalRow();
        int column = move.getGoalColumn();
        if (row < 0 || row >= board.getRows() || column < 0 || column >= board.getCols()) {
            return false; // Move is out of bounds
        }
        return board.getPieceAt(row, column) instanceof NullPiece; // Move is valid if cell is empty
    }
}
