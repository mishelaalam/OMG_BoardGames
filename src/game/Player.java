package game;

public class Player {
    private User user;
    private String username;
    private boolean isTurn;
    private boolean hasWon;
    private int numOfPieces;

    //Constructors
    public Player(User user){
        this.user = user;
        this.username = user.getUsername();
        this.isTurn = false;
        this.hasWon = false;
        this.numOfPieces = 0;
    }
}
