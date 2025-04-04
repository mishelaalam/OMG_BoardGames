package game.checkers;

import game.*;

import matchmaking.eloranking.AbstractELORanking;
import game.Move;
import utilities.User;

import java.util.ArrayList;


/**
 * The CheckersGameLogic class is responsible for the game logic of the checkers game.
 * It checks if the game is won, if the game is a draw, updates the board, checks if the move is valid, and checks if the player is black.
 * It implements the IGameLogic interface.
 */
public class CheckersGameLogic implements IGameLogic {
    CheckersBoard board;

    ArrayList<CheckersMove> Moves; // used to store move object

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
     * counter for keeping track of amount of moves without a capture
     * if 40 moves occur without a capture, the game is a draw
     */
    private int movesWithoutCapture = 0; // init counter for moves without capture
    /**
     * boolean flag for state endGame
     * if true, the game is over
     */
    private boolean endGame = false; // init endGame flag

//    /**
//     * makeMove method
//     * to make a move
//     *
//     * @param move   object instance of move being made
//     * @param player object instance of player making the move
//     */
//    public void makeMove(CheckersMove move, Player player) {
//        // update the board
//        updateBoard(move);
//        // add the move to the moves array
//        Moves.add(move);
//        // check if the move is a capture
//        if (checkCaptureIsAvailable(move)) {
//            // capture the piece
//            capturePiece(move.getGoalRow(), move.getGoalColumn());
//        }
//        // check if the move will promote a piece to a king
//        // if the move will promote then call CheckersPiece.promote()
//        if (move.getGoalRow() == 0 || move.getGoalRow() == 7) {
//            // get the piece at the destination
//            CheckersPiece piece = (CheckersPiece) board.getPieceAt(move.getGoalRow(), move.getGoalColumn());
//            // promote the piece
//            piece.promote();
//        }
//
//        // HANDLED IN GAMECONTROLLER
////         check if the move is a valid move
//        if (isValidMove(move)) {
//            // update the board
//            updateBoard(move);
//        }
//        // check if the move is a win
//        if (checkWin(player)) {
//            // end the game
//            endGame();
//        }
//        // check if the game is a draw
//        if (checkDraw()) {
//            // end the game
//            endGame();
//        }
//        // check if the move is a capture
//        if (checkCaptureIsAvailable(move)) {
//            // make capture
//            capturePiece(move.getGoalRow(), move.getGoalColumn());
//        } else {
//            // increment the movesWithoutCapture counter
//            movesWithoutCapture++;
//        }
//        // check if the move is a draw
//        if (checkDraw()) {
//            // end the game
//            endGame();
//        }
//    }

    /**
     * endGame method
     * to end the game
     * when called, sets the endGame flag to true
     * prints "Game Over" <-- print message can be removed if its being handled in Controller
     */
    private void endGame() {
        // end the game
        endGame = true;
        System.out.println("Game Over");
    }

    /**
     * Captures (removes) the piece located at (row, col)
     *
     * @param row
     * @param col
     */
    public void capturePiece(int row, int col) {
        Piece piece = board.getPieceAt(row, col);
        if (piece instanceof CheckersPiece capturedPiece) {
            // Mark the piece as removed
            capturedPiece.remove();

            // Remove from the board
            CheckersMove checkersMove = new CheckersMove(row, col, row, col);
            board.updateBoard(checkersMove, new NullPiece());

            // reset movesWithoutCapture counter
            movesWithoutCapture = 0;
        }
    }


    /**
     * Checks if the game is won
     * if 0 pieces of a player, return true
     *
     * @return true if the game is won, false otherwise
     */
    @Override
    public boolean checkWin(Player player) {
        // loop through the board and count each player piece
        int player1 = 0;    // init player1 piece count
        int player2 = 0;    // init player2 piece count
        // loop through the rows
        for (int i = 0; i < board.getRows(); i++) {
            // loop through the cols
            for (int j = 0; j < board.getCols(); j++) {
                Piece piece = board.getPieceAt(i, j);   // construct piece --> getPieceAt may need to call updateBoard() instead to find positions
                // check if piece is not null and has a valid move
                if (!(piece instanceof NullPiece)) {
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

    /**
     * Checks if the game is a draw.
     * if neither player can force a win (3 options):
     * if players agree to end --> could suggest that draw is advised
     * if the same board position occurs 3 times (3 times repeat rule)
     * 40 move rule (no capture or king move in 40 moves = end)
     *
     * @return true if the game is a draw, false otherwise
     */
    @Override
    public boolean checkDraw() {   // add piece transformation, add lastMove(ArrayList)
        // check move count without capture
        if (movesWithoutCapture == 40) {
            return true;
        }

        CheckersMove lastMove = Moves.get(Moves.size() - 1);

        // check if repeatedMoves() returns true
        if (repeatedMoves(lastMove, recentMoves)) { // <-- idk where lastMove should come from
            return true;
        }

        // check board for any possible isValidMove
        // for every piece on the board construct a move and check if it is valid
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                // if piece is not null
                if (!(board.getPieceAt(i, j) instanceof NullPiece)) {
                    // if the piece is not a king
                    if (!((((CheckersPiece) board.getPieceAt(i, j)).isKing()))) {
                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
                        // check if move is valid
                        if (isValidMove(moveForwardLeft) || isValidMove(moveForwardRight)) {
                            return false;
                        }
                    } else {
                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
                        CheckersMove moveBackwardRight = new CheckersMove(i, j, i - 1, j + 1);
                        CheckersMove moveBackwardLeft = new CheckersMove(i, j, i - 1, j - 1);
                        // check if move is valid
                        if (isValidMove(moveForwardLeft) || isValidMove(moveForwardRight) || isValidMove(moveBackwardLeft) || isValidMove(moveBackwardRight)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;   // return true if no valid move exists
    }


    @Override
    public boolean isValidMove(Move move) {

        CheckersMove checkersMove = (CheckersMove) move;
        Player activePlayer = board.currentlyMoving();      // the player executing checkersMove

        // variables for readability
        int originRow = checkersMove.getOriginRow();
        int originCol = checkersMove.getOriginColumn();
        int goalRow = checkersMove.getGoalRow();
        int goalCol = checkersMove.getGoalColumn();
        int rowDiff = goalRow - originRow;
        int colDiff = goalCol - originCol;

        CheckersPiece activePiece = (CheckersPiece)(board.getPieceAt(originRow,originCol));

        if(goalRow > 7 || goalCol > 7){ // squares beyond the 8x8 grid cannot be moved to
            return false;
        }else if(checkRed(goalRow,goalCol)){  // red squares can never be moved to
            return false;
        } else if (activePlayer != activePiece.getOwner()) { // pieces not owned by the active player cannot be moved during said player's turn
            return false;
        } else if (!(board.getPieceAt(goalRow,goalCol) instanceof NullPiece)) { // pieces cannot move to occupied squares
            return false;
        }

        // exhaustively defining explicitly valid move conditions -> anything not fitting these conditions is invalid

        if(activePiece.getPlayerNum() == 1){     // if the moving piece is white (starting at bottom of checkerboard)
            if(rowDiff == 1 && (colDiff == 1 || colDiff == -1)){ // valid move one row forward + one column to the left or right
                return true;
            } else if (rowDiff == 2 && (colDiff == 2 || colDiff == -2) && checkCaptureIsAvailable(checkersMove)) { // checking for forward capturing moves for both white kings and non-kings
                return true;
            } else if(rowDiff == -1 && (colDiff == 1 || colDiff == -1) && activePiece.isKing()){ //only kings can move backwards
                return true;
            } else if (rowDiff == -2 && (colDiff == -2 || colDiff == 2) && checkCaptureIsAvailable(checkersMove)) { // only kings can capture pieces while moving diagonally backwards
                return true;
            }
        } else if (activePiece.getPlayerNum() == 2) {   // if the moving piece is red (starting at bottom of checkerboard)
            if(rowDiff == -1 && (colDiff == 1 || colDiff == -1)){ // valid move one row forward + one column to the left or right
                return true;
            } else if (rowDiff == -2 && (colDiff == 2 || colDiff == -2) && checkCaptureIsAvailable(checkersMove)) { // checking for forward capturing moves for both red kings and non-kings
                return true;
            } else if(rowDiff == 1 && (colDiff == 1 || colDiff == -1) && activePiece.isKing()){ //only kings can move backwards
                return true;
            } else if (rowDiff == 2 && (colDiff == -2 || colDiff == 2) && checkCaptureIsAvailable(checkersMove)) { // only kings can capture pieces while moving diagonally backwards
                return true;
            }
        }

        return false;   //explicit valid and invalid cases handled, everything else is invalid


    }


    /**
     * Moves the piece at the specified original position to the goal position and sets a NullPiece at the original position
     *
     * @param move   The move made and is to be reflected on the board
     * @param player The player who made the move
     */
    @Override
    public void updateBoard(Move move, Player player) {
        CheckersMove checkersMove = (CheckersMove) move;

        // just setting intuitive variable names
        int originRow = checkersMove.getOriginRow();
        int originCol = checkersMove.getOriginColumn();

        if (checkCaptureIsAvailable(checkersMove)) {
            capturePiece(checkersMove.getGoalRow(), checkersMove.getGoalColumn());
            movesWithoutCapture = 0;
        } else {
            movesWithoutCapture++;
        }

        // check if the move will promote a piece to a king
        // if the move will promote then call CheckersPiece.promote()
        if (checkersMove.getGoalRow() == 0 || checkersMove.getGoalRow() == 7) {
            // get the piece at the destination
            CheckersPiece piece = (CheckersPiece) board.getPieceAt(checkersMove.getGoalRow(), checkersMove.getGoalColumn());
            piece.promote();
        }

        CheckersPiece piece = (CheckersPiece) board.getPieceAt(originRow, originCol);
        board.updateBoard(checkersMove, piece);
    }


    /**
     * Helper method to check if a square on the checkerboard is red (pieces cannot be on red squares)
     *
     * @param row the row of a particular square on the Checkers Board
     * @param col the col of a particular square on the Checkers Board
     * @return True or False depending on whether the square is red or not
     */
    public boolean checkRed(int row, int col) {
        // checking for even row, even column
        if (row % 2 == 0 && col % 2 == 0) {
            return false;
        }
        // checking for odd row, odd column
        if (row % 2 != 0 && col % 2 != 0) {
            return false;
        }
        // if neither, square is red
        return true;

    }


    /**
     * repeatedMoves
     * a method to check if the same board position has occured 3 times
     * This will be used by isDraw() to determine if the game is a draw
     *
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


    /**
     * Checks if the given move is a valid capture move.
     *
     * @param move the CheckersMove to check for capture availability.
     * @return true if the move results in a capture; false otherwise.
     */
    public boolean checkCaptureIsAvailable(CheckersMove move) {
        // Calculate the row and column differences of the move.
        int rowDiff = move.getGoalRow() - move.getOriginRow();
        int colDiff = move.getGoalColumn() - move.getOriginColumn();

        // A capture move must move exactly two cells diagonally.
        if (rowDiff != 2 || colDiff != 2) {
            return false;
        }

        // Calculate the coordinates of the cell in the middle of the move.
        int midRow = (move.getOriginRow() + move.getGoalRow()) / 2;
        int midCol = (move.getOriginColumn() + move.getGoalColumn()) / 2;

        // Get the moving piece and the piece in the middle cell.
        Piece movingPiece = board.getPieceAt(move.getOriginRow(), move.getOriginColumn());
        Piece jumpedPiece = board.getPieceAt(midRow, midCol);

        // If there is no piece in the middle, it is not a capture move.
        if (jumpedPiece instanceof NullPiece) {
            return false;
        }

        // Cast the pieces to CheckersPiece to compare their player numbers.
        CheckersPiece Moving = (CheckersPiece) movingPiece;
        CheckersPiece Jumped = (CheckersPiece) jumpedPiece;

        // The move is a valid capture if the piece in the middle belongs to the opponent.
        return Moving.getPlayerNum() != Jumped.getPlayerNum();
    }

}




