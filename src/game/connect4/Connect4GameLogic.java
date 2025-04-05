package game.connect4;

import game.IGameLogic;
import game.NullPiece;
import game.Piece;
import game.*;

public class Connect4GameLogic implements IGameLogic {
    Connect4Board board;

    //Constructors
    public Connect4GameLogic(Connect4Board board) {
        this.board = board;
    }

    /**
     * uses helper functions to determine win
     *
     * @param player current player making move
     */

    @Override
    public boolean checkWin(Player player) {
        //checks if any of these functions are true
        return checkVertical(player) || checkLeftDiagonal(player) || checkRightDiagonal(player) || checkHorizontal(player);
    }

    /**
     * Checks for a vertical win condition for the specified player.
     * A vertical win occurs when four of the player's pieces are placed consecutively
     * in the same column.
     *
     * @param player The player for whom to check the win condition.
     * @return true if a vertical win is found; false otherwise.
     */

    private boolean checkVertical(Player player) {
        int id = player.getPlayerNum();
        int rows = board.getRows();
        int cols = board.getCols();

        for (int col = 0; col < cols; col++) {
            for (int row = 0; row <= rows - 4; row++) {
                boolean isWin = true;
                for (int offset = 0; offset < 4; offset++) {
                    Piece piece = board.getPieceAt(row + offset, col);
                    if (piece instanceof NullPiece || piece.getPlayerNum() != id) {
                        isWin = false;
                        break;
                    }
                }
                if (isWin) return true;
            }
        }
        return false;
    }

    /**
     * Checks for a left diagonal win condition (↘ direction) for the specified player.
     * A left diagonal win occurs when four of the player's pieces are placed consecutively
     * from top-left to bottom-right.
     *
     * @param player The player for whom to check the win condition.
     * @return true if a left diagonal win is found; false otherwise.
     */
    private boolean checkLeftDiagonal(Player player) {
        int id = player.getPlayerNum();
        int rows = board.getRows();
        int cols = board.getCols();

        for (int row = 0; row <= rows - 4; row++) {
            for (int col = 0; col <= cols - 4; col++) {
                boolean isWin = true;
                for (int offset = 0; offset < 4; offset++) {
                    Piece piece = board.getPieceAt(row + offset, col + offset);
                    if (piece == null || piece.getPlayerNum() != id) {
                        isWin = false;
                        break;
                    }
                }
                if (isWin) return true;
            }
        }
        return false;
    }

    /**
     * Checks for a right diagonal win condition (↙ direction) for the specified player.
     * A right diagonal win occurs when four of the player's pieces are placed consecutively
     * from top-right to bottom-left.
     *
     * @param player The player for whom to check the win condition.
     * @return true if a right diagonal win is found; false otherwise.
     */
    private boolean checkRightDiagonal(Player player) {
        int id = player.getPlayerNum();
        int rows = board.getRows();
        int cols = board.getCols();

        for (int row = 0; row <= rows - 4; row++) {
            for (int col = 3; col < cols; col++) {
                boolean isWin = true;
                for (int offset = 0; offset < 4; offset++) {
                    Piece piece = board.getPieceAt(row + offset, col - offset);
                    if (piece instanceof NullPiece || piece.getPlayerNum() != id) {
                        isWin = false;
                        break;
                    }
                }
                if (isWin) return true;
            }
        }
        return false;
    }

    /**
     * Checks for a horizontal win condition for the specified player.
     * A horizontal win occurs when four of the player's pieces are placed consecutively
     * in the same row.
     *
     * @param player The player for whom to check the win condition.
     * @return true if a horizontal win is found; false otherwise.
     */
    private boolean checkHorizontal(Player player) {
        int id = player.getPlayerNum();
        int rows = board.getRows();
        int cols = board.getCols();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col <= cols - 4; col++) {
                boolean isWin = true;
                for (int offset = 0; offset < 4; offset++) {
                    Piece piece = board.getPieceAt(row, col + offset);
                    if (piece instanceof NullPiece || piece.getPlayerNum() != id) {
                        isWin = false;
                        break;
                    }
                }
                if (isWin) return true;
            }
        }
        return false;
    }



    /**
     * Checks if the highest row is empty, if not the game continues
     *
     * @return True if highest row is empty, False otherwise
     */
    @Override
    public boolean checkDraw() {
        for (int j = 0; j < board.getCols(); j++) {
            if (board.getPieceAt(board.getRows() - 1, j) instanceof NullPiece) {
                return false;
            }
        }
        return true;
    }

    /**
     * Reflects the change in the board after a piece is dropped in one of the columns
     *
     * @param move   The move made and is to be reflected on the board
     * @param player The player who made the move
     */
    @Override
    public void updateBoard(Move move, Player player) {
        board.updateBoard(move, new Connect4Piece(player, player.getPlayerNum()));
    }


    /**
     * Searches the column the user has selected to find the null value at the bottom-most index
     * Makes the piece 'fall' to the bottom of the grid by searching from the bottom to the top
     * of the grid
     *
     * @param board
     * @param searchColumnIndex
     * @return the index of the column where the first null value is located
     */
    public static int findFirstEmptySpace(Piece[][] board, int searchColumnIndex) {
        int rowIndex = 0;
        for (int i = board.length - 1; i >= 0; i--) {
            if (board[i][searchColumnIndex] == null) {
                rowIndex = i;
                return rowIndex;
            }
        }
        return -1;
    }


    /**
     * Check if the desired tile is an empty spot by checking if the piece at that coordinates is a NullPiece
     *
     * @param move The move made by the user
     * @return True if it is a valid move, False otherwise
     */
    @Override
    public boolean isValidMove(Move move, Player activePlayer) {
        int row = move.getGoalRow();
        int column = move.getGoalColumn();

        Piece piece = board.getPieceAt(row, column);
        return piece instanceof NullPiece;
    }
}
