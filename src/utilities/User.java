package utilities;

import java.util.ArrayList;
import java.util.HashMap;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;
import matchmaking.MatchRequest;


public class User {
    // base attributes, authentication
    private String username;
    private String email;
    private String password;
    private String profile; //again for auth, what dos profile entail
    private final int MAX_PASSWORD_LENGTH = 6; // read-only

    //multiplayer class diagram attributes
    private String serverIP;
    private int port;
    private int rank;
    private String onlineStatus;
    //private List<String, Object> matchHistory; //for multiplayer, what kinda of match history data type do you want

    //matchmaking variables
    private ArrayList<AbstractELORanking> rankingList;
    int playerID;
    private HashMap<String, MatchRequest> matchRequests;

    // Constructor
    public User(String username, String email, String password, String profile, String serverIP, int port, ArrayList<AbstractELORanking> rankingList, HashMap<String, MatchRequest> matchRequests) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.profile = profile; //for auth, what does this specifically mean?
        this.serverIP = serverIP;
        this.port = port;
        //this.matchHistory = new List<String, Object>();//what is the match history data type?

        this.rankingList = rankingList;
        CheckersELORanking checkersELORanking = new CheckersELORanking();
        ConnectFourELORanking connectFourELORanking = new ConnectFourELORanking();
        TicTacToeELORanking ticTacToeELORanking = new TicTacToeELORanking();
        this.rankingList.add(checkersELORanking);
        this.rankingList.add(connectFourELORanking);
        this.rankingList.add(ticTacToeELORanking);

        this.matchRequests = matchRequests;

    }

    // Common Methods / Authentication

    /**
     * Retrieves the username of the player.
     *
     * @return the username of the player.
     */
    public String getUsername() {
        return username;
    }

    /**
     * @return the email of the player
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the username for the player.
     *
     * @param username The new username to be set for the player.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Sets the email address for the player.
     *
     * @param email The new email address to be set for the player.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the password for the player.
     *
     * @param password The new password to be set for the player.
     * @throws IllegalArgumentException if the password is less than
     *                                  {@link #MAX_PASSWORD_LENGTH} characters long.
     */
    public void setPassword(String password) {
        if (password.length() >= MAX_PASSWORD_LENGTH) {
            this.password = password;
        } else {
            throw new IllegalArgumentException("Password must be at least " + MAX_PASSWORD_LENGTH + " characters long.");
        }
    }


    //authetncation UserDatabaseStub implemented this

    /**
     * Deletes the player's account.
     *
     * @return true if the account was deleted, false if it failed.
     */
    public boolean deleteAccount() {
        //should we talk to the database stub?
        return true;
    }

    // Multiplayer
//implemented log in and log out in authentication manager
    /*    *
     * Logs the player in with the given username and password.
     *
     * @param username The username to log in with.
     * @param password The password to log in with.
     *
     * @throws NullPointerException if either the username or password
     *         provided is null.
     */
    public void login(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            this.onlineStatus = "Online";
            System.out.println("Login successful.");
        } else {
            System.out.println("Login failed.");
        }
    }


//implemented log in and log out in authentication manager

    /**
     * Logs the player out, disconnecting them from the server.
     */
    public void logout() {
        this.onlineStatus = "Offline";
        System.out.println("Logged out.");
    }

    /**
     * Sends a game invite to the given player.
     *
     * @param username The username of the player to invite.
     */
    public void sendInvite(String username) {
        System.out.println("Invite sent to " + username);
    }

    /**
     * Simulates receiving a game invite from another player.
     */
    public void receiveInvite() {
        System.out.println("Invite received.");
    }

    /**
     * Sends a friend request to the specified player.
     *
     * @param username The username of the player to whom the friend request is sent.
     */
    public void addFriend(String username) {
        System.out.println("Friend request sent to " + username);
    }

    /**
     * Simulates receiving a friend request from another player.
     */
    public void receiveFriendReq() {
        System.out.println("Friend request received.");
    }

    /**
     * Returns the win/loss record for the current player.
     */
    public void getWinLossRecord() {
        //should you talk to the database about this? or have ir return the list of match histories ?
    }

    /**
     * @param username The username of the player whose online status
     *                 is to be retrieved.
     * @return The online status of the player.
     */
    public String getOnlineStatus(String username) {
        return this.onlineStatus; //why do we pass in username? is this a function that the user has or is used to find user? maybe database of users?
    }

    /**
     * @return The current rank of the player.
     */
    public int getRank() {
        return this.rank;
    }

    /**
     * @param username The username of the player whose recent games are to be retrieved.
     */
    public void getRecentGames(String username) {
        //talk to the database? or get from the list of match histories? you pass in the username but the user already has a set username?
    }

    //match making functions

    public int getPlayerID() {
        return playerID;
    }

    public AbstractELORanking getCheckersRanking() {
        return getRankingList().getFirst();
    }

    public AbstractELORanking getConnectFourRanking() {
        return getRankingList().get(1);
    }

    public AbstractELORanking getTicTacToeRanking() {
        return getRankingList().getLast();
    }

    public ArrayList<AbstractELORanking> getRankingList() {
        return rankingList;
    }

    public HashMap<String, MatchRequest> getMatchRequests() {
        return matchRequests;
    }

    public void receiveMatchRequest(MatchRequest request) {
        getMatchRequests().put(request.getChallenger().getUsername(), request);
    }
}