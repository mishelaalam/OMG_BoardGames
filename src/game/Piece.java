package game;

/**
 * Represents an abstract game piece that belongs to a player.
 * Each piece is associated with a {@link Player} and a player number.
 * This class is intended to be extended by specific types of game pieces.
 */
public abstract class Piece {

    /** The owner of the piece. */
    private final Player owner;

    /** The numeric identifier of the player (e.g., 1 or 2). */
    private final int playerNum;

    /**
     * Constructs a new Piece with the specified owner and player number.
     *
     * @param owner      the player who owns this piece
     * @param playerNum  the numeric identifier of the player (e.g., 1 or 2)
     */
    public Piece(Player owner, int playerNum) {
        this.owner = owner;
        this.playerNum = playerNum;
    }



    /**
     * Returns a string representation of the piece.
     * This implementation returns "1" if the player number is 1,
     * otherwise it returns "2".
     *
     * @return a string representing the player number
     */
    @Override
    public String toString() {
        if (playerNum == 1) {
            return "1";
        }

        return "2";
    }

    /**
     * Returns the player who owns this piece.
     *
     * @return the owner of the piece
     */
    public Player getOwner() {
        return owner;
    }


    /**
     * Returns the numeric identifier of the player who owns this piece.
     *
     * @return the player number (e.g., 1 or 2)
     */
    public int getPlayerNum() {
        return playerNum;
    }
}
