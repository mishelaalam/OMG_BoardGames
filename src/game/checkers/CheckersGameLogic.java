package game.checkers;

import game.IGameLogic;

import game.Player;

import game.Piece;


/**
 * The CheckersGameLogic class is responsible for the game logic of the checkers game.
 * It checks if the game is won, if the game is a draw, updates the board, checks if the move is valid, and checks if the player is black.
 * It implements the IGameLogic interface.
 */
public class CheckersGameLogic implements IGameLogic {
    CheckersBoard board = new CheckersBoard(8, 8);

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

    /**
     * Checks if the game is a draw.
     * if neither player can force a win (3 options):
     *      if players agree to end --> could suggest that draw is advised
     *      if the same board position occurs 3 times (3 times repeat rule)
     *      40 move rule (no capture or king move in 40 moves = end)
     * @return true if the game is a draw, false otherwise
     */
    public boolean checkDraw() {
        // check move count without capture
        if (movesWithoutCapture() == 40) {
            return true;
        }
        // check if players have made same move within 3 turns 3 times
            // take coordinates of recent move in array that is 3 elements and shifts one out as a new one is added
        int repeatMove = 0; // init repeat move counter
        //loop through recent moves array
        for (int i = 0; i < recentMoves.length; i++) {
            // check if move is the same as the previous move
            if (move == recentMoves) {
                // increment counter
                repeatMove++;
            }
        }
        // if counter reaches 3, return true
        if(repeatMove == 3) {
            return true;
        }
        // check the board and isValid move
        // loop through the rows
        for (int i = 0; i < board.getRows(); i++) {
            // loop through the cols
            for (int j = 0; j < board.getCols(); j++) {
                // check isValidMove for any piece
                if (board.isValidMove(new CheckersMove())) {    // instance of ChecekersMove() will need params when built
                    return false;   // return false if valid move exists
                }
            }
        }
        return true;   // return true if no valid move exists
    }


    public void updateBoard(CheckersMove move) {

        // just setting intuitive variable names
        int originRow = move.getfromRow();
        int originCol = move.getfromCol();
        int goalRow = move.gettoRow();
        int goalCol = move.gettoCol();

        // check legality of player's chosen move
        if (isValidMove(move)) {
            // if valid, execute move, updating board accordingly
            CheckersPiece piece = board.getPieceAt(originRow, originCol);
            board.setPieceAt(piece, goalRow, goalCol);
        } else {
            // if not, move does not execute, turn continues until player chooses a valid move
            while (!isValidMove(move)) {
                System.out.println("Invalid move");
                // not really sure how this would be handled yet
            }
        }

    }

    public boolean isValidMove(CheckersMove move) {
        int originRow = move.getfromRow();
        int originCol = move.getfromCol();
        int goalRow = move.gettoRow();
        int goalCol = move.gettoCol();

        // first checking if destination is a black square
        if (checkBlack(goalRow, goalCol)) {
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
    public boolean checkBlack(int row, int col) {
        // checking for even row, even column
        if (row % 2 == 0 && col % 2 == 0) {
            return true;
        }
        // checking for odd row, odd column
        if (row % 2 != 0 && col % 2 != 0) {
            return true;
        }
        // if neither, square is not black
        return false;

    }

    /**
     * count amount of captures of player
     * @return int
     */
    public int countCaptures() {
        int captureCounter = 0; // init capture counter
        // loop through the rows
        for (int i = 0; i < board.getRows(); i++) {
            // loop through the cols
            for (int j = 0; j < board.getCols(); j++) {
                // check if piece is captured
                if (board.getPieceAt(i, j).isAlive() == false) {
                    captureCounter++;   // increment counter
                }
            }
        }
        return captureCounter;
    }

    /**
     * check is a player has forfeited
     * @return bool
     */
    public boolean checkForfeit() {
        // if isForeit flag is true return true
        if (isForfeit == true) {    // <-- needs to come from wherever settings are
            return true;
        }
        return false;
    }


    /**
     * movesWithoutCapture <-- this should probably move into CheckersMove.java
     * a counter to count how many moves have occured between two players without a capture occuring
     * This will be used by isDraw() to determine if the game is a draw
     * @return int
     */
    public int movesWithoutCapture() {
        int moveCounter = 0;    // init move counter
        // if move occurs without a capture, increment counter
        if (isCapture == false) {               // <-- needs to come from super class
            moveCounter++;  // increment counter
        }
        // if capture occurs, reset counter
        else {
            moveCounter = 0;    // reset counter
        }
        return moveCounter;
    }
}






