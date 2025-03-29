package game.connect4;

import game.IGameLogic;
import game.NullPiece;
import game.Piece;
import game.*;

public class Connect4GameLogic implements IGameLogic {
    Board board;
    //Constructors
    public Connect4GameLogic(Board board){
        this.board = board;
    }
    /**
     * uses helper functions to determine win
     * @param player current player making move
     *
     */

    public boolean checkWin(Player player){
        //checks if any of these functions are true
        if(checkVertical(player) || checkLeftDiagnocal(player) || checkRightDiagonal(player) || checkHorizontal(player) == true){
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
    private boolean checkLeftDiagnoal(Player player){
        return true;
    }
    private boolean checkRightDiagonal(Player player){
        return true;
    }
    private boolean checkHorizontal(Player player){
        return true;
    }

    private Connect4Board board;

    public Connect4GameLogic(Connect4Board board) {
        this.board = board;
    }


    @Override
    public boolean checkWin() {
        return false;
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
