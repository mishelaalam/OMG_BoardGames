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

//    private boolean checkVertical(Player player) {
//        boolean isWin = true;
//        int rowsaved = -1;
//        int colsaved = -1;
//        int id = player.getPlayerNum();
//        Piece[][] grid = board.getGrid();
//        for (Piece[] rows : grid) {
//            rowsaved += 1;
//            for (int x = 0; x >= board.getCols(); x++) {
//                Piece rowpiece = rows[x];
//                if (rowpiece.getPlayerNum() == id) {
//                    for (int y = 1; x <= 3; x++) {
//                        try {
//                            if (board.getPieceAt(rowsaved + y, x).getPlayerNum() != id) {
//                                isWin = false;
//                            }
//                        } catch (ArrayIndexOutOfBoundsException exception) {
//                            continue;
//                        }
//                    }
//                    if (isWin) {
//                        return isWin;
//                    }
//                    isWin = true;
//                }
//
//            }
//
//        }
//        return false;
//    }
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



//    private boolean checkLeftDiagonal(Player player) {
//        boolean isWin = true;
//        int rowsaved = -1;
//        int colsaved = -1;
//        int id = player.getPlayerNum();
//        Piece[][] grid = board.getGrid();
//        for (Piece[] rows : grid) {
//            rowsaved += 1;
//            for (int x = 0; x >= board.getCols(); x++) {
//                Piece rowpiece = rows[x];
//                if (rowpiece.getPlayerNum() == id) {
//                    for (int y = 1; x <= 3; x++) {
//                        try {
//                            if (board.getPieceAt(rowsaved + y, x + y).getPlayerNum() != id) {
//                                isWin = false;
//                            }
//                        } catch (ArrayIndexOutOfBoundsException exception) {
//                            continue;
//                        }
//                    }
//                    if (isWin) {
//                        return isWin;
//                    }
//                    isWin = true;
//                }
//
//            }
//
//        }
//        return false;
//    }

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

//    private boolean checkRightDiagonal(Player player) {
//        boolean isWin = true;
//        int rowsaved = -1;
//        int colsaved = -1;
//        int id = player.getPlayerNum();
//        Piece[][] grid = board.getGrid();
//        for (Piece[] rows : grid) {
//            rowsaved += 1;
//            for (int x = 0; x >= board.getCols(); x++) {
//                Piece rowpiece = rows[x];
//                if (rowpiece.getPlayerNum() == id) {
//                    for (int y = 1; x <= 3; x++) {
//                        try {
//                            if (board.getPieceAt(rowsaved + y, x - y).getPlayerNum() != id) {
//                                isWin = false;
//                            }
//                        } catch (ArrayIndexOutOfBoundsException exception) {
//                            continue;
//                        }
//                    }
//                    if (isWin) {
//                        return isWin;
//                    }
//                    isWin = true;
//                }
//
//            }
//
//        }
//        return false;
//    }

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


//    private boolean checkHorizontal(Player player) {
//        boolean isWin = true;
//        int rowsaved = -1;
//        int colsaved = -1;
//        int id = player.getPlayerNum();
//        Piece[][] grid = board.getGrid();
//        for (Piece[] rows : grid) {
//            rowsaved += 1;
//            for (int x = 0; x >= board.getCols(); x++) {
//                Piece rowpiece = rows[x];
//                if (rowpiece.getPlayerNum() == id) {
//                    for (int y = 1; x <= 3; x++) {
//                        try {
//                            if (board.getPieceAt(rowsaved, x + y).getPlayerNum() != id) {
//                                isWin = false;
//                            }
//                        } catch (ArrayIndexOutOfBoundsException exception) {
//                            continue;
//                        }
//                    }
//                    if (isWin) {
//                        return isWin;
//                    }
//                    isWin = true;
//                }
//
//            }
//
//        }
//        return false;
//    }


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

//    /**
//     * Creates a new piece in the column selected by the user
//     * And then calls updateBoard
//     *
//     * @param column
//     * @param Connect4Piece
//     */
//    public void placePiece(int rowIndex, int column, Piece Connect4Piece, Piece[][] board) {
//        if (isValidMove(rowIndex, column) && findFirstEmptySpace(board, column) > -1) {
//            board[rowIndex][column] = Connect4Piece;
//            updateBoard();
//        }
//    }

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
