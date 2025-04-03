package game.checkers;

import game.IGameLogic;

import game.Move;
import game.Player;

import game.Piece;


/**
 * The CheckersGameLogic class is responsible for the game logic of the checkers game.
 * It checks if the game is won, if the game is a draw, updates the board, checks if the move is valid, and checks if the player is black.
 * It implements the IGameLogic interface.
 */
public class CheckersGameLogic implements IGameLogic {
    CheckersBoard board;

    /**
     * Constructs a CheckersGameLogic object with the specified board.
     *
     * @param board
     * @return a CheckersGameLogic object
     */
    public CheckersGameLogic(CheckersBoard board) {
        this.board = board;     // set the board
    }
    /**
     * array of recent moves to check for draw
     * array should only store history of 3 moves
     * when adding a new move to history, shift all elements to the left
     */
    private CheckersMove[] recentMoves = new CheckersMove[3]; // init array of 3 moves


    /**
     * Captures (removes) the piece located at (row, col)
     *
     * @param row
     * @param col
     */
    public void capturePiece(int row, int col) {
        CheckersPiece capturedPiece = (CheckersPiece) board.getPieceAt(row, col);
        if (capturedPiece != null) {
            // Mark the piece as removed
            capturedPiece.remove();
            // Remove from the board
            board.setPieceAt(row, col, null);
        }
    }


    /**
     * Checks if the game is won
     * if 0 pieces of a player, return true
     *
     * @return true if the game is won, false otherwise
     */
    public boolean checkWin() {
        // loop through the board and count each player piece
        int player1 = 0;    // init player1 piece count
        int player2 = 0;    // init player2 piece count
        // loop through the rows
        for (int i = 0; i < board.getRows(); i++) {
            // loop through the cols
            for (int j = 0; j < board.getCols(); j++) {
                Piece piece = board.getPieceAt(i, j);   // construct piece --> getPieceAt may need to call updateBoard() instead to find positions
                // check if piece is not null and has a valid move
                if (piece != null) {
                    // check if piece is player 1 or player 2
                    if (piece.toString().equals("1")) {
                        player1++; // increment p1 piece count
                    }
                    // check if piece is player 1 or player 2
                    else if (piece.toString().equals("2")) {
                        player2++; // increment p2 piece count
                    }
                }
            }
        }
        if (player1 == 0 || player2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean checkWin(Player player) {
        return false;
    }

    // THIS ONLY PLACEHOLDER FOR CHECKDRAW BEFORE EVERYTHING IN THE ACTUAL CHECKDRAW FUNCTION IS FIGURED OUT
    @Override
    public boolean checkDraw() {
        return false;
    }

    /**
     * Checks if the game is a draw.
     * if neither player can force a win (3 options):
     * if players agree to end --> could suggest that draw is advised
     * if the same board position occurs 3 times (3 times repeat rule)
     * 40 move rule (no capture or king move in 40 moves = end)
     *
     * @return true if the game is a draw, false otherwise
     */
//    public boolean checkDraw() {
//        // check move count without capture
//        if (movesWithoutCapture() == 40) {
//            return true;
//        }
//        // check if repeatedMoves() returns true
//        if (repeatedMoves(lastMove, recentMoves) == true) { // <-- idk where lastMove should come from
//            return true;
//        }
//
//        // check board for any possible isValidMove
//        // for every piece on the board construct a move and check if it is valid
//        for (int i = 0; i < board.getRows(); i++) {
//            for (int j = 0; j < board.getCols(); j++) {
//                // if piece is not null
//                if (board.getPieceAt(i, j) != null) {
//                    // if the piece is not a king
//                    if (!((CheckersPiece) board.getPieceAt(i, j)).isKing()) {
//                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
//                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
//                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
//                        // check if move is valid
//                        if (isValidMove(moveForwardLeft) || isValidMove(moveForwardRight)) {
//                            return false;
//                        }
//                    } else {
//                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
//                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
//                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
//                        CheckersMove moveBackwardRight = new CheckersMove(i, j, i - 1, j + 1);
//                        CheckersMove moveBackwardLeft = new CheckersMove(i, j, i - 1, j - 1);
//                        // check if move is valid
//                        if (isValidMove(moveForwardLeft) || isValidMove(moveForwardRight) || isValidMove(moveBackwardLeft) || isValidMove(moveBackwardRight)) {
//                            return false;
//                        }
//                    }
//                }
//            }
//        }
//        return true;   // return true if no valid move exists
//    }


    // TODO: deal with this mandatory method?
    @Override
    public boolean isValidMove(Move move) {
        CheckersMove checkersMove = (CheckersMove) move;
        int originRow = checkersMove.getFromRow();
        int originCol = checkersMove.getFromColumn();
        int goalRow = checkersMove.getToRow();
        int goalCol = checkersMove.getToColumn();

        // first checking if destination is a white square
        if (checkWhite(goalRow, goalCol)) {
            return false;
        }

        // case for valid non-capturing move to an empty spot one row ahead + one col to left or right (kings are exceptions not accounted for yet)
        if ((goalRow == originRow + 1) && ((goalCol == originCol + 1) || (goalCol == originCol - 1))) {
            if (board.getPieceAt(goalRow, goalCol) == null) {
                return true;
            }
//            } else {
//                // goal position not empty & one of p1's pieces is occupying it
//                // player1 placeholder for host player
//                if (board.getPieceAt(goalRow, goalCol).getPlayerNum() == player1.getPlayerNum) {
//                    return false;
//                } else {
//                    // one of p2's pieces occupying it - check if a subsequent move is valid
//                    if (board.getPieceAt(goalRow + 1, goalCol + 1) == null || board.getPieceAt(goalRow + 1, goalCol - 1) == null) {
////                        player1.setTurn(); //if a capture is available, the player must make it
//                        return true;
//                    }
//                }
//            }
        }

        // case for attempting to move two rows forward and 0 or two columns to the sides - only legal when capturing

        else if (goalRow == originRow + 2 && ((goalCol == originCol) || (goalCol == originCol + 2))) {

        }


        //finally, check for case where move may result in a 'take' of an enemy piece

        return false;
    }


    /**
     * Reflects the change in position of a piece on the board after a move is made
     * @param move The move made and is to be reflected on the board
     * @param player The player who made the move
     */
    public void updateBoard(Move move, Player player) {
        CheckersMove checkersMove = (CheckersMove) move;

        // just setting intuitive variable names
        int originRow = checkersMove.getFromRow();
        int originCol = checkersMove.getFromColumn();

        CheckersPiece piece = (CheckersPiece) board.getPieceAt(originRow, originCol);
        board.updateBoard(checkersMove, piece);
    }

//    public boolean isValidMove(CheckersMove move) {
//        int originRow = move.getFromRow();
//        int originCol = move.getFromColumn();
//        int goalRow = move.getToRow();
//        int goalCol = move.getToColumn();
//
//        // first checking if destination is a white square
//        if (checkWhite(goalRow, goalCol)) {
//            return false;
//        }
//
//        // case for valid non-capturing move to an empty spot one row ahead + one col to left or right (kings are exceptions not accounted for yet)
//        if ((goalRow == originRow + 1) && ((goalCol == originCol + 1) || (goalCol == originCol - 1))) {
//            if (board.getPieceAt(goalRow, goalCol) == null) {
//                return true;
//            }
////            } else {
////                // goal position not empty & one of p1's pieces is occupying it
////                // player1 placeholder for host player
////                if (board.getPieceAt(goalRow, goalCol).getPlayerNum() == player1.getPlayerNum) {
////                    return false;
////                } else {
////                    // one of p2's pieces occupying it - check if a subsequent move is valid
////                    if (board.getPieceAt(goalRow + 1, goalCol + 1) == null || board.getPieceAt(goalRow + 1, goalCol - 1) == null) {
//////                        player1.setTurn(); //if a capture is available, the player must make it
////                        return true;
////                    }
////                }
////            }
//        }
//
//        // case for attempting to move two rows forward and 0 or two columns to the sides - only legal when capturing
//
//        else if (goalRow == originRow + 2 && ((goalCol == originCol) || (goalCol == originCol + 2))) {
//
//        }
//
//
//        //finally, check for case where move may result in a 'take' of an enemy piece
//
//        return false;
//    }

    // Helper method to check if a square on the checkerboard is black (pieces cannot be on black squares)
    public boolean checkWhite(int row, int col) {
        // checking for even row, even column
        if (row % 2 == 0 && col % 2 == 0) {
            return false;
        }
        // checking for odd row, odd column
        if (row % 2 != 0 && col % 2 != 0) {
            return false;
        }
        // if neither, square is white
        return true;

    }


    public boolean captureAvailable(CheckersMove move) {
        return false;
    }

    /**
     * movesWithoutCapture <-- this should probably move into CheckersMove.java
     * a counter to count how many moves have occured between two players without a capture occuring
     * This will be used by isDraw() to determine if the game is a draw
     *
     * @return int
     */
//    public int movesWithoutCapture() {
//        int moveCounter = 0;    // init move counter
//        // if move occurs without a capture, increment counter
//        if (bisCapture == false) {               // <-- needs to come from super class
//            moveCounter++;  // increment counter
//        }
//        // if capture occurs, reset counter
//        else {
//            moveCounter = 0;    // reset counter
//        }
//        return moveCounter;
//    }

    /**
     * repeatedMoves
     * a method to check if the same board position has occured 3 times
     * This will be used by isDraw() to determine if the game is a draw
     * @param lastMove
     * @param recentMoves
     */
    public boolean repeatedMoves(CheckersMove lastMove, CheckersMove[] recentMoves) {
        // counter for repeated moves
        int repeatedMoves = 0;
        // check if the last move is the same as any of the recent moves
        for (int i = 0; i < recentMoves.length; i++) {
            if (lastMove == recentMoves[i]) {
                repeatedMoves++;
            }
        }
        if (repeatedMoves >= 3) {
            return true;
        }
        return false;








    }
}







