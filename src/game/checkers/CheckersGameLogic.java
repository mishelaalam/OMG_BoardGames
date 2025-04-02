package game.checkers;

import game.IGameLogic;

import game.NullPiece;
import game.Player;

import game.Piece;
import matchmaking.eloranking.AbstractELORanking;
import utilities.User;

import java.util.ArrayList;


/**
 * The CheckersGameLogic class is responsible for the game logic of the checkers game.
 * It checks if the game is won, if the game is a draw, updates the board, checks if the move is valid, and checks if the player is black.
 * It implements the IGameLogic interface.
 */
public class CheckersGameLogic implements IGameLogic {

    CheckersBoard board = new CheckersBoard(8, 8);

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

    /**
     * makeMove method
     *      to make a move
     * @param move object instance of move being made
     * @param player object instance of player making the move
     */
    public void makeMove(CheckersMove move, Player player) {
        // update the board
        updateBoard();
        // add the move to the moves array
        Moves.add(move);
        // check if the move is a capture
        if (checkCaptureIsAvailable(move)) {
            // capture the piece
            capturePiece(move.getToRow(), move.getToColumn());
        }
        // check if the move will promote a piece to a king
            // if the move will promote then call CheckersPiece.promote()
        if (move.getToRow() == 0 || move.getToRow() == 7) {
            // get the piece at the destination
            CheckersPiece piece = (CheckersPiece) board.getPieceAt(move.getToRow(), move.getToColumn());
            // promote the piece
            piece.promote();
        }
        // check if the move is a valid move
        if (isValidMove(move.getToRow(), move.getToColumn())) {
            // update the board
            updateBoard();
        }
        // check if the move is a win
        if (checkWin(player)) {
            // end the game
            endGame();
        }
        // check if the game is a draw
        if (checkDraw()) {
            // end the game
            endGame();
        }
        // check if the move is a capture
        if (checkCaptureIsAvailable(move)) {
            // make capture
            capturePiece(move.getToRow(), move.getToColumn());
        }else{
            // increment the movesWithoutCapture counter
            movesWithoutCapture++;
        }
        // check if the move is a draw
        if (checkDraw()) {
            // end the game
            endGame();
        }
    }

    /**
     * endGame method
     *       to end the game
     *  when called, sets the endGame flag to true
     *  prints "Game Over" <-- print message can be removed if its being handled in Controller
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
        Piece capturedPiece = board.getPieceAt(row, col);
        if (!(capturedPiece instanceof NullPiece)) {
            CheckersPiece capturedPiece1 = (CheckersPiece)capturedPiece;
            // Mark the piece as removed
            capturedPiece1.remove();
            // Remove from the board
            board.setPieceAt(row, col, new NullPiece());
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
        if (repeatedMoves(lastMove, recentMoves) == true) { // <-- idk where lastMove should come from
            return true;
        }

        // check board for any possible isValidMove
        // for every piece on the board construct a move and check if it is valid
        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getCols(); j++) {
                // if piece is not null
                if (board.getPieceAt(i, j) != null) {
                    // if the piece is not a king
                    if (((((CheckersPiece)board.getPieceAt(i, j)).isKing())) == false){
                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
                        // check if move is valid
                        if (isValidMove(moveForwardLeft.getToRow(), moveForwardLeft.getToColumn()) || isValidMove(moveForwardRight.getToRow(), moveForwardRight.getToColumn())) {
                            return false;
                        }
                    } else {
                        // construct every possible move for that piece (checkers only move diagonally forward, kings move diagonally in all directions)
                        CheckersMove moveForwardRight = new CheckersMove(i, j, i + 1, j + 1);
                        CheckersMove moveForwardLeft = new CheckersMove(i, j, i + 1, j - 1);
                        CheckersMove moveBackwardRight = new CheckersMove(i, j, i - 1, j + 1);
                        CheckersMove moveBackwardLeft = new CheckersMove(i, j, i - 1, j - 1);
                        // check if move is valid
                        if (isValidMove(moveForwardLeft.getToRow(), moveForwardLeft.getToColumn()) || isValidMove(moveForwardRight.getToRow(), moveForwardRight.getToColumn()) || isValidMove(moveBackwardLeft.getToRow(), moveBackwardLeft.getToColumn()) || isValidMove(moveBackwardRight.getToRow(), moveBackwardRight.getToColumn())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;   // return true if no valid move exists
    }


    /**
     * Method for updating the state of the board based on the most recent move
     * Handles moving pieces from one square to another, removing captured pieces, and adjusting the status of said pieces accordingly - to be discussed
     */
    @Override
    public void updateBoard(){
        CheckersMove move = new CheckersMove(0,0,1,1);
        // just setting intuitive variable names
        int originRow = move.getFromRow();
        int originCol = move.getFromColumn();
        int goalRow = move.getToRow();
        int goalCol = move.getToColumn();

        // check legality of player's chosen move
        if (isValidMove(move.getToRow(),move.getToColumn())) {
            // if valid, execute move, updating board accordingly
            CheckersPiece piece = (CheckersPiece) board.getPieceAt(originRow, originCol);
            board.setPieceAt(goalRow, goalCol, piece);
        } else {
            // if not, move does not execute, turn continues until player chooses a valid move
            while (!isValidMove((move.getToRow()), (move.getToColumn()))) {
                System.out.println("Invalid move");
                // not really sure how this would be handled yet
            }
        }

    }

    /**
     * method to check whether the moving player's chosen move is legal
     *
     * @param
     * @return True or False depending on the legality of the move
     */
    @Override
    public boolean isValidMove(int row, int column) {

        CheckersMove move = new CheckersMove(0,0,1,1);

        int originRow = move.getFromRow();
        int originCol = move.getFromColumn();
        int goalRow = move.getToRow();
        int goalCol = move.getToColumn();

        ArrayList<AbstractELORanking> dummyArray = new ArrayList<AbstractELORanking>();
        User user1 = new User("dummy", "dummy.email", "password", "profile", "1.1.1.1", 1, dummyArray);
        User user2 = new User("dummy", "dummy.email", "password", "profile", "2.2.2.2", 2, dummyArray);
        Player player1 = new Player(user1);
        Player player2 = new Player(user2);

        // first checking if destination is a white square
        if (checkWhite(goalRow, goalCol)) {
            return false;
        }

        // case for valid non-capturing move to an empty spot one row ahead + one col to left or right (kings are exceptions not accounted for yet)
        if ((goalRow == originRow + 1) && ((goalCol == originCol + 1) || (goalCol == originCol - 1))) {
            if (board.getPieceAt(goalRow, goalCol) == null) {
                return true;
            } else if (board.getPieceAt(goalRow, goalCol).getOwner() == player1) {
                // player tries to move piece onto a position occupied by their own piece
                return false;
            } else { // reached when goal position occupied by enemy piece
                if (isValidMove(goalRow + 1, goalCol + 1) || isValidMove(goalRow + 1, goalCol - 1)) {
                    // if a capture is valid, player is forced to move to a valid position after moving their piece onto the captured one.
                    if(board.getPieceAt(originRow,originCol).getPlayerNum() == 1){
                        player1.setTurn(true);
                        player2.setTurn(false);
                    }else if(board.getPieceAt(originRow,originCol).getPlayerNum() == 2){
                        player2.setTurn(true);
                        player1.setTurn(false);
                    }
                } else {
                    // no successive valid moves available, capture is impossible
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check if a square on the checkerboard is white (pieces cannot be on white squares)
     *
     * @param row the row of a particular square on the Checkers Board
     * @param col the col of a particular square on the Checkers Board
     * @return True or False depending on whether the square is white or not
     */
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
     * @param move the CheckersMove to check for capture availability.
     * @return true if the move results in a capture; false otherwise.
     */
    public boolean checkCaptureIsAvailable(CheckersMove move) {
        // Calculate the row and column differences of the move.
        int rowDiff = move.getToRow() - move.getFromRow();
        int colDiff = move.getToColumn() - move.getFromColumn();

        // A capture move must move exactly two cells diagonally.
        if (rowDiff != 2 || colDiff != 2) {
            return false;
        }

        // Calculate the coordinates of the cell in the middle of the move.
        int midRow = (move.getFromRow() + move.getToRow()) / 2;
        int midCol = (move.getFromColumn() + move.getToColumn()) / 2;

        // Get the moving piece and the piece in the middle cell.
        Piece movingPiece = board.getPieceAt(move.getFromRow(), move.getFromColumn());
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



