package game.ticTacToe;

import game.Piece;
import game.Player;

/**
 * The {@code TicTacToePiece} class represents a piece in the Tic Tac Toe game.
 * It extends the {@code Piece} class and is associated with a specific player.
 * This class provides a way to represent the player's move on the Tic Tac Toe board.
 *
 * <p>The piece is either owned by player 1 or player 2, and its string representation
 * is simply the player's number ("1" or "2") depending on the ownership of the piece.</p>
 */
public class TicTacToePiece extends Piece {

    /**
     * Creates a new instance of the Tic Tac Toe piece.
     * This constructor initializes the piece with an owner and the player's number.
     *
     * @param owner The player who owns this piece
     * @param playerNum The number of the player (1 or 2)
     */
    public TicTacToePiece(Player owner, int playerNum) {
        super(owner, playerNum);
    }

    /**
     * Returns a string representation of the Tic Tac Toe piece.
     * This method returns the player's number as a string ("1" or "2") representing the piece.
     *
     * @return The string representation of the piece, which is either "1" or "2" based on the player
     */
    @Override
    public String toString(){
        return super.toString(); // "1" or "2"
    }
}
