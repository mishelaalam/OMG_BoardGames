package game.connect4;

import game.IGameLogic;
import game.NullPiece;
import game.Piece;
import game.*;

public class Connect4GameLogic implements IGameLogic {
    Connect4Board board;
    //Constructors
    public Connect4GameLogic(Connect4Board board){
        this.board = board;
    }
    /**
     * uses helper functions to determine win
     * @param player current player making move
     *
     */

    @Override
    public boolean checkWin(Player player){
        //checks if any of these functions are true
        if(checkVertical(player) || checkLeftDiagonal(player) || checkRightDiagonal(player) || checkHorizontal(player) == true){
            return true;
        }
        return false;

    }
    private boolean checkVertical(Player player){
        int rowsaved = -1;
        int colsaved = -1;
        //Piece piece = player.getPiece;
        Piece[][] grid = board.getGrid();
        for(Piece[] rowpieces: grid){
            rowsaved += 1;
            for(Piece colpieces: rowpieces){
                colsaved += 1;
                //if(Piece == piece.get){
                for(int x = 1;x <= 3; x++){
                    //if(grid[(rowsaved + x)][colsaved] == Piece]
                }
            }

        }
        return true;
    }
    private boolean checkLeftDiagonal(Player player){
        return true;
    }
    private boolean checkRightDiagonal(Player player){
        return true;
    }
    private boolean checkHorizontal(Player player){
        return true;
    }


    /**
     * Checks if the highest row is empty, if not the game continues
     * @return True if highest row is empty, False otherwise
     */
    @Override
    public boolean checkDraw() {
        for (int j = 0; j < board.getCols(); j++) {
            if (board.getPieceAt(board.getRows() -1, j) instanceof NullPiece) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void updateBoard() {

    }

    /**
     * Checks for a valid move before calling place piece
     * Allows user's selected move to be placed on the board
     *
     * @param columns
     * @param piece
     */
    public void updateBoard(int columns, Piece piece) {

    }

    /**
     * Creates a new piece in the column selected by the user
     * And then calls updateBoard
     *
     * @param column
     * @param Connect4Piece
     */
    public void placePiece(int rowIndex, int column, Piece Connect4Piece, Piece[][] board) {
        if (isValidMove(rowIndex, column) && findFirstEmptySpace(board, column) > -1) {
            board[rowIndex][column] = Connect4Piece;
            updateBoard();
        }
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
     * @param row The row of the desired move
     * @param column The column of the desired move
     * @return True if it is a valid move, False otherwise
     */
    @Override
    public boolean isValidMove(int row, int column) {
        Piece piece = board.getPieceAt(row, column);
        return piece instanceof NullPiece;
    }
}
