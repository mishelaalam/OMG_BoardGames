package game.connect4;
import game.IGameLogic;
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
    private boolean checkLeftDiagnocal(Player player){
        return true;
    }
    private boolean checkRightDiagonal(Player player){
        return true;
    }
    private boolean checkHorizontal(Player player){
        return true;
    }
}
