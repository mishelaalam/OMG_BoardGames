package game.checkers;

import game.IGameLogic;
import game.Player;

public class CheckersGameLogic implements IGameLogic {

    CheckersBoard board = new CheckersBoard(8, 8);

    public void updateBoard(CheckersMove move){

        // just setting intuitive variable names
        int originRow = move.getfromRow();
        int originCol = move.getfromCol();
        int goalRow = move.gettoRow();
        int goalCol = move.gettoCol();

        // check legality of player's chosen move
        if(isValidMove(move)){
            // if valid, execute move, updating board accordingly
            CheckersPiece piece = board.getPieceAt(originRow, originCol);
            board.setPieceAt(piece, goalRow, goalCol);
        }
        else{
            // if not, move does not execute, turn continues until player chooses a valid move
            while(!isValidMove(move)){
                System.out.println("Invalid move");
                // not really sure how this would be handled yet
            }
        }

    }

    public boolean isValidMove(CheckersMove move){
        int originRow = move.getfromRow();
        int originCol = move.getfromCol();
        int goalRow = move.gettoRow();
        int goalCol = move.gettoCol();

        // first checking if destination is a black square
        if(checkBlack(goalRow,goalCol)){
            return false;
        }

        // {case for valid move to an empty spot one row ahead
        // have to decide with team on how to get the current move's 'owner' and colour first
        // move has to be within 1 row (only forwards) if not first move and piece not king
        // move has to be within 1 col (left or right)}

        //finally, check for case where move may result in a 'take' of an enemy piece

        return false;
    }

    // Helper method to check if a square on the checkerboard is black (pieces cannot be on black squares)
    public boolean checkBlack(int row, int col){
        // checking for even row, even column
        if(row%2 == 0 && col%2 == 0){
            return true;
        }
        // checking for odd row, odd column
        if(row%2 != 0 && col%2 != 0){
            return true;
        }
        // if neither, square is not black
        return false;
    }

}
