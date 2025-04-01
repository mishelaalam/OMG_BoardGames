package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;


public class Client {
    String serverIP;
    int port;
    String username;
    String password;
    int rank;
    onlineStatus onlineStatus;
    ArrayList<String> matchHistory;
    private final String playerId;
    private final Server server;
    private final Database database;


    //Constructors
    public Client() {
        this.matchHistory = new ArrayList<String>();
        this.serverIP = "ServerIP";
        this.port = 1;
        this.username = "testUserName";
        this.password = "testPassword";
        this.rank = 1;
        this.onlineStatus = networking.onlineStatus.ONLINE;
    }

    public Client(String playerId, Server server, Database database) {
        this.playerId = playerId;
        this.server = server;
        this.database = database;
    }


    public onlineStatus getOnlineStatus() {
        return onlineStatus;
    }
    //Stubs for functions. Return void for now as we need database setup to do any of these things

    public void login(String username, String password) {
        return;
    }

    public void sendInvite(String username){

    }
    //IDK if this needs username for individual who is receiving invite, or maybe we need both usernames.
    public void recieveInvite(String usernamesend, String usernamerecieve) {
        return;
    }
    public void recieveInvite(String username) {
        return;
    }
    public void addFriend(String username) {
        return;
    }
    public void recieveFriendRequest(String username) {
        return;
    }
    public void getRecord() {
        return;
    }
    public int getRank() {
        return rank;
    }
    public String changeName(String username) {
        username = "New Username";
        return username;
    }
    public void deleteAccount(String username, String password) {
        username = "";
        password = "";
        return;
    }
    public void logout(String username) {
        onlineStatus = networking.onlineStatus.OFFLINE;
        return;
    }
}

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public void requestTopPlayers(String gameType) {
        List<String> topPlayers = Server.getTopPlayers(gameType);
        System.out.println("top 10 players of " + gameType + ": " + topPlayers);
    }

    /**
     * @param player1Id - the player 1s id
     * @param player2Id - the player 1s id
     * @param winnerId - the player 1s id
     * @post the player record is updated
     *
     * function to call the server's update player record method
     */
    public void updatePlayerRecords(String player1Id, String player2Id, String winnerId) {
        Server.updatePlayerRecords(player1Id, player2Id, winnerId);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player ranking from database
     */
    public void requestPlayerRanking(String playerId) {
        AbstractELORanking ranking = Server.getPlayerRanking(playerId);
        System.out.println(playerId + " in ranked at " + ranking);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player record from the database
     */
    public void requestPlayerRecord(String playerId) {
        Database.PlayerRecord record = Server.getPlayerRecord(playerId);
        System.out.printf("%s: %d wins: %d, loss: %d tie: %n", playerId, record.wins, record.losses, record.ties);
    }
}