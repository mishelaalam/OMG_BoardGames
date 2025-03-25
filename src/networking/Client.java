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

    public void login(String username, String password) {
        return;
    }

    public void sendInvite(String username){

    }
}
