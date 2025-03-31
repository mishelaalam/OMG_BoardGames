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
        if(checkVertical(player) || checkLeftDiagonal(player) || checkRightDiagonal(player) || checkHorizontal(player)){
            return true;
        }
        return false;

    }
    private boolean checkVertical(Player player) {
        boolean isWin = true;
        int rowsaved = -1;
        int colsaved = -1;
        int id = player.getPlayerNum();
        Piece[][] grid = board.getGrid();
        for (Piece[] rows : grid) {
            rowsaved += 1;
            for(int x = 0; x >= board.getCols(); x++){
                Piece rowpiece = rows[x];
                if (rowpiece.getPlayerNum() == id) {
                    for (int y = 1; x <= 3; x++) {
                        try {
                            if (board.getPieceAt(rowsaved + y, x).getPlayerNum() != id) {
                                isWin = false;
                            }
                        } catch (ArrayIndexOutOfBoundsException exception) {
                            continue;
                        }
                    }
                    if (isWin) {
                        return isWin;
                    }
                    isWin = true;
                }

            }

        }return false;
    }
    private boolean checkLeftDiagonal(Player player){
        boolean isWin = true;
        int rowsaved = -1;
        int colsaved = -1;
        int id = player.getPlayerNum();
        Piece[][] grid = board.getGrid();
        for (Piece[] rows : grid) {
            rowsaved += 1;
            for(int x = 0; x >= board.getCols(); x++){
                Piece rowpiece = rows[x];
                if (rowpiece.getPlayerNum() == id) {
                    for (int y = 1; x <= 3; x++) {
                        try {
                            if (board.getPieceAt(rowsaved + y, x + y).getPlayerNum() != id) {
                                isWin = false;
                            }
                        } catch (ArrayIndexOutOfBoundsException exception) {
                            continue;
                        }
                    }
                    if (isWin) {
                        return isWin;
                    }
                    isWin = true;
                }

            }

        }return false;
    }
    private boolean checkRightDiagonal(Player player){
        boolean isWin = true;
        int rowsaved = -1;
        int colsaved = -1;
        int id = player.getPlayerNum();
        Piece[][] grid = board.getGrid();
        for (Piece[] rows : grid) {
            rowsaved += 1;
            for(int x = 0; x >= board.getCols(); x++){
                Piece rowpiece = rows[x];
                if (rowpiece.getPlayerNum() == id) {
                    for (int y = 1; x <= 3; x++) {
                        try {
                            if (board.getPieceAt(rowsaved + y, x - y).getPlayerNum() != id) {
                                isWin = false;
                            }
                        } catch (ArrayIndexOutOfBoundsException exception) {
                            continue;
                        }
                    }
                    if (isWin) {
                        return isWin;
                    }
                    isWin = true;
                }

            }

        }return false;
    }
    private boolean checkHorizontal(Player player){
        boolean isWin = true;
        int rowsaved = -1;
        int colsaved = -1;
        int id = player.getPlayerNum();
        Piece[][] grid = board.getGrid();
        for (Piece[] rows : grid) {
            rowsaved += 1;
            for(int x = 0; x >= board.getCols(); x++){
                Piece rowpiece = rows[x];
                if (rowpiece.getPlayerNum() == id) {
                    for (int y = 1; x <= 3; x++) {
                        try {
                            if (board.getPieceAt(rowsaved, x + y).getPlayerNum() != id) {
                                isWin = false;
                            }
                        } catch (ArrayIndexOutOfBoundsException exception) {
                            continue;
                        }
                    }
                    if (isWin) {
                        return isWin;
                    }
                    isWin = true;
                }

            }

        }return false;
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
