package game;

import utilities.User;

public class Player {
    private User user;

    private int playerNum;
    private String username;
    private boolean isTurn;
    private boolean hasWon;
    private int numOfPieces;

    //Constructors
    public Player(User user, int playerNum){
        this.user = user;
        this.playerNum = playerNum;
        this.username = user.getUsername();
        this.isTurn = false;
        this.hasWon = false;
        this.numOfPieces = 0;
    }

    // Marks the player as the winner
    public void setWin() {
        this.hasWon = true;
    }

    // Checks if the player has won
    public boolean hasWon() {
        return hasWon;
    }

    // Sets whether it's this player's turn
    public void setTurn(boolean setTo) {
        this.isTurn = setTo;
    }

    // Checks if it's this player's turn
    public boolean isTurn() {
        return isTurn;
    }

    // Get the username
    public String getUsername () {
        return this.username;
    }

    public int getPlayerNum() {return playerNum;}
}
