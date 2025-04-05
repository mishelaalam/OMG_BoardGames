package game.connect4;

import game.Piece;
import game.Player;

/**
 * The {@code Connect4Piece} class represents a piece in the Connect 4 game.
 * It extends the {@code Piece} class and is associated with a specific player.
 * This class provides a way to represent the player's move on the Connect 4 board.
 *
 * <p>The piece is either owned by player 1 or player 2, and the piece color or
 * representation is determined by the player's number ("1" or "2").</p>
 */
public class Connect4Piece extends Piece {

    /**
     * Creates a new instance of the Connect 4 piece.
     * This constructor initializes the piece with an owner and the player's number.
     *
     * @param owner The player who owns this piece
     * @param playerNum The number of the player (1 or 2)
     */
    public Connect4Piece(Player owner, int playerNum) {
        super(owner, playerNum);
    }
}
