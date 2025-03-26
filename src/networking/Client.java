package networking;
import java.util.*;

public class Client {
    String serverIP;
    int port;
    String username;
    String password;
    int rank;
    onlineStatus onlineStatus;
    ArrayList<String> matchHistory;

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
