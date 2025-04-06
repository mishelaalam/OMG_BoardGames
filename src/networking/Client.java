package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;
import utilities.User;
import networking.Data;

public class Client {
    String serverIP;
    int port;
    User user;
    private final Server server;
    private Data data;
    private NetworkManager networkManager;

    //Constructors
    public Client() {
        this.serverIP = "ServerIP";
        this.port = 1234;
        this.server = new Server(serverIP);
        this.data = new Data();
        this.networkManager = new NetworkManager();
    }

    public int getPort() {
        return port;
    }

    public String getServerIP() {
        return serverIP;
    }

    public Server getServer() {
        return server;
    }

    // Constructor with parameters
    public Client(User user, String serverIP, int port, Data data) {
        this.serverIP = serverIP;
        this.port = port;
        this.user = user;
        this.server = new Server(serverIP);
        this.data = data;
        this.networkManager = new NetworkManager();
    }

    public void setData(Data data) {
        this.data = data;
    }

    public Data getData() {
        return data;
    }

    public User getUser() {
        return user;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setServerIP(String serverIP) {
        this.serverIP = serverIP;
    }

    public onlineStatus getOnlineStatus() {
        return user.getOnlineStatus();
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void login(String username, String password) {
        if (data.getDatabase().containsKey(username)) {
            HashMap<String, Object> userData = data.getDatabase().get(username);

            // Simple password check (in a real system, this would involve encryption)
            if (user != null && password.equals(user.getPassword())) {

                user.setOnlinestatus(onlineStatus.ONLINE);

                // Load user data
                loadUserData(user);

            }
        }
    }


    private void loadUserData(User user) {
        // Load user data from the User object
         setServerIP(user.getServerIP());
        setPort(user.getPort());
        setUser(user);

    }
    public void updatePlayerRecords(String player1Id, String player2Id, String winnerId, GameType gameType) {
        // computeIfAbsent is for adding to when data isnt there yet (edge cases for new player)
        HashMap<GameType, Data.PlayerRecord> p1Info = (HashMap<GameType, Data.PlayerRecord>) data.getDatabase().get(player1Id).get("playerRecords");
        Data.PlayerRecord p1Record = p1Info.get(gameType);
        HashMap<GameType, Data.PlayerRecord> p2Info = (HashMap<GameType, Data.PlayerRecord>) data.getDatabase().get(player2Id).get("playerRecords");
        Data.PlayerRecord p2Record = p2Info.get(gameType);

        // if there is no winner add the tie record to both players
        if (winnerId == null) {
            p1Record.ties++;
            p2Record.ties++;
        }
        // if player one is determined as winner add to the player 1 win record, and add to player 2 lose record
        else if (winnerId.equals(player1Id)) {
            p1Record.wins++;
            p2Record.losses++;
        }
        // if player one is determined as winner add to the player 2 win record, and add to player 1 lose record
        else if (winnerId.equals(player2Id)) {
            p1Record.losses++;
            p2Record.wins++;
        }
    }

    public void sendInvite(User recievingUser) {


        ((ArrayList<User>) data.getDatabase().get(recievingUser.getUsername()).get("Invites")).add(user);
            // Create dummy client for the target user
            Client targetClient = new Client(recievingUser, recievingUser.getServerIP(), recievingUser.getPort(), data);

            // Establish connection and send data
            networkManager.initializeConnection("invite_" + System.currentTimeMillis(),
                    this,
                    targetClient,
                    false,
                    0);
            networkManager.sendData(data, this, targetClient);
        }

    public void recieveInvite(User sendUser) {
        ((ArrayList<User>) data.getDatabase().get(user.getUsername()).get("Invites")).add(sendUser);
        }


    public void addFriend(User recievingUser, User sendingUser) {
            HashMap<String, Object> myUserData = data.getDatabase().get(sendingUser.getUsername());
            HashMap<String, Object> friendUserData = data.getDatabase().get(recievingUser.getUsername());

                // Add to my friends list
                ArrayList<User> myFriends = (ArrayList<User>) myUserData.get("Friends");

                // Check if already a friend
                boolean alreadyFriend = false;
                for (User friend : myFriends) {
                    if (friend.getUsername().equals(recievingUser.getUsername())) {
                        alreadyFriend = true;
                        break;
                    }
                }

                if (!alreadyFriend) {
                    myFriends.add(recievingUser);

                    // Send a friend request to the other user
                    sendFriendRequest(recievingUser);
                }
            }

    private void sendFriendRequest(User otheruser) {
        //This might only be working locally and not storing the values into the local version and not updating the database
            HashMap<String, Object> friendUserData = data.getDatabase().get(otheruser.getUsername());



                // Add to their friend requests list
                ArrayList<User> friendRequests = (ArrayList<User>) friendUserData.get("FriendRequests");

                // Check if request already exists
                boolean requestExists = false;
                for (User requester : friendRequests) {
                    if (requester.getUsername().equals(user.getUsername())) {
                        requestExists = true;
                        break;
                    }
                }

                if (!requestExists) {
                    friendRequests.add(user);
                }
            }

    public void recieveFriendRequest(User sendUser) {

        // Here you would typically show UI to accept/decline
        // For this implementation, we'll auto-accept
        acceptFriendRequest(sendUser);
    }

    public void acceptFriendRequest(User user1) {
            HashMap<String, Object> myUserData = data.getDatabase().get(user.getUsername());
                ArrayList<User> friendRequests = (ArrayList<User>) myUserData.get("FriendRequests");
                ArrayList<User> friends = (ArrayList<User>) myUserData.get("Friends");

                // Find the user in the requests list
                User requesterUser = null;
                for (User user : friendRequests) {
                    if (user.getUsername().equals(user1.getUsername())) {
                        requesterUser = user;
                        break;
                    }
                }

                if (requesterUser != null) {
                    // Remove from requests and add to friends
                    friendRequests.remove(requesterUser);
                    friends.add(requesterUser);
                }
            }

    public void getRecord() {
        displayRecord();
    }


    public void changeName(String newUsername) {
        if (data.getDatabase().containsKey(newUsername)) {

            //how to say username is taken
        } else {
            // Get my user data
            HashMap<String, Object> myUserData = data.getDatabase().get(user.getUsername());
                // Update username in User object
                user.setUsername(newUsername);

                // Move data to new key in database
            data.getDatabase().remove(user.getUsername());
                data.getDatabase().put(newUsername, myUserData);


                // Update local username
        }
    }
    public void changeEmail(String newEmail) {
            // Get my user data
            HashMap<String, Object> myUserData = data.getDatabase().get(user.getUsername());
            // Update username in User object
            user.setEmail(newEmail);

            // Move data to new key in database
            data.getDatabase().get(user.getUsername()).remove("Email");
            data.getDatabase().get(user.getUsername()).put("Email", newEmail);
            // Update local username
        }
    public void changePassword(String password) {
        // Get my user data
        // Update username in User object
        user.setPassword(password);

        // Move data to new key in database
        data.getDatabase().get(user.getUsername()).remove("Password");
        data.getDatabase().get(user.getUsername()).put("Password", password);
        // Update local username
    }
        public boolean checkUserEmail(String email){
        Set<String> usersnames = data.getDatabase().keySet();
        for(String users: usersnames){
            if(data.getDatabase().get(users).get("Email").equals(email)){
                return true;
            }

        }
        return true;
        }

    public void deleteAccount(String username, String password) {
        if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
            // Remove from database
            data.getDatabase().remove(username);

            // Reset local data
            user.deleteAccount();
        }
    }

    public void logout() {
            user.setOnlinestatus(onlineStatus.OFFLINE);
    }

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     * Create a TemporaryPlayerClass (from matchmaking team's code) for stub and make that player join the queue
     */
    public void joinQueue() {
        server.addPlayerToQueue(user);
        user.setOnlinestatus(onlineStatus.INGAME);
    }

    /**
     * @pre - player joined a match
     * @post - the match detailed is returned and synced to the server
     * @param match- the match detail
     *
     */
    public void onMatchFound(Match match) {

    }

    /**
     * @pre - player exists
     * @post - player record displayed
     *
     */
    public Data.PlayerRecord displayRecord() {
        return(Data.PlayerRecord) data.getDatabase().get(user.getUsername()).get("playerRecords");
    }

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public ArrayList<AbstractELORanking> requestTopPlayers(String gameType) {
        return server.getPlayersRankings(gameType, this);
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
        server.updatePlayerRecords(player1Id, player2Id, winnerId);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player ranking from database
     */
    public AbstractELORanking requestPlayerRanking(String playerId) {
        return server.getPlayerRanking(this);

    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player record from the database
     */

}