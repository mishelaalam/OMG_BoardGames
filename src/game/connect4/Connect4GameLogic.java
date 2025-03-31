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
     * @param columns
     * @param piece
     */
    public void updateBoard(int columns, Piece piece) {
        if (isValidMove(board.getRows(), board.getCols())){
            placePiece(columns, piece);
        }
    }

    /**
     * Checks that the column selected by the user is not full
     * Creates a new piece in the column selected by the user
     * @param columns
     * @param piece
     */
    public void placePiece(int columns, Piece piece) {
        assert(columns >= 0 && columns < board.getCols());
        Connect4Piece newPiece = (Connect4Piece) board.getPieceAt(board.getRows() -1, board.getCols());

        board.setPiece(board.getRows(), board.getCols(), newPiece);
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
