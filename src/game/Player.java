package game;

import utilities.User;

/**
 * Represents a player in the game.
 * <p>Each player has a unique username, a player number, and flags indicating
 * whether it's their turn or if they have won the game.</p>
 */
public class Player {

    /** The numeric identifier of the player (e.g., 1 or 2). */
    private final int playerNum;

    /** The username of the player. */
    private final String username;

    private final User user;

    /** Whether it is currently this player's turn. */
    private boolean isTurn;

    /** Whether this player has won the game. */
    private boolean hasWon;

    /**
     * Constructs a new Player based on a {@link User} and player number.
     *
     * @param user       the user object containing player information
     * @param playerNum  the numeric identifier for the player
     */
    public Player(User user, int playerNum){
        this.playerNum = playerNum;
        this.username = user.getUsername();
        this.user = user;
        this.isTurn = false;
        this.hasWon = false;
    }

    public User getUser() {
        return user;
    }

    /**
     * Marks this player as the winner of the game.
     */
    public void setWin() {
        this.hasWon = true;
    }

    /**
     * Returns whether this player has won the game.
     */
    public boolean hasWon() {
        return hasWon;
    }

    /**
     * Sets whether it is this player's turn.
     */
    public void setTurn(boolean setTo) {
        this.isTurn = setTo;
    }

    /**
     * Returns whether it is this player's turn.
     *
     * @return True if it is the player's turn; False otherwise
     */
    public boolean isTurn() {
        return isTurn;
    }

    /**
     * Returns the username of the player.
     *
     * @return the player's username
     */
    public String getUsername () {
        return this.username;
    }

    /**
     * Returns the numeric identifier of the player.
     *
     * @return the player number
     */
    public int getPlayerNum() {return playerNum;}
}
