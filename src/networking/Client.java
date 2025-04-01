package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;
import utilities.User;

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
    private final Data data;
    private NetworkManager networkManager;

    //Constructors
    public Client() {
        this.matchHistory = new ArrayList<String>();
        this.serverIP = "ServerIP";
        this.port = 1234;
        this.username = "testUserName";
        this.password = "testPassword";
        this.rank = 1000;
        this.onlineStatus = networking.onlineStatus.ONLINE;

        this.playerId = username;
        this.server = new Server();
        this.database = new Database();
        this.data = new Data();
        this.networkManager = new NetworkManager();
    }

    // Constructor with parameters
    public Client(String username, String password, String serverIP, int port) {
        this.matchHistory = new ArrayList<String>();
        this.serverIP = serverIP;
        this.port = port;
        this.username = username;
        this.password = password;
        this.rank = 1000;
        this.onlineStatus = networking.onlineStatus.OFFLINE;

        this.playerId = username;
        this.server = new Server();
        this.database = new Database();
        this.data = new Data();
        this.networkManager = new NetworkManager();
    }

    public onlineStatus getOnlineStatus() {
        return onlineStatus;
    }

    public void login(String username, String password) {
        if (data.getDatabase().containsKey(username)) {
            HashMap<String, Object> userData = data.getDatabase().get(username);
            User user = (User) userData.get("User");

            // Simple password check (in a real system, this would involve encryption)
            if (user != null && password.equals(user.getPassword())) {
                this.username = username;
                this.password = password;
                this.onlineStatus = networking.onlineStatus.ONLINE;
                System.out.println("Login successful for user: " + username);

                // Load user data
                loadUserData(user);
            } else {
                System.out.println("Invalid password for user: " + username);
            }
        } else {
            System.out.println("User not found: " + username);
        }
    }

    private void loadUserData(User user) {
        // Load user data from the User object
        this.serverIP = user.getServerIP();
        this.port = user.getPort();

        // Load rankings if available
        ArrayList<AbstractELORanking> rankings = user.getEloRankings();
        if (rankings != null && !rankings.isEmpty()) {
            // For simplicity, just using the first ranking in the list
            this.rank = rankings.get(0).getRank();
        }

        // Load match history (if implemented in User class)
        // this.matchHistory = user.getMatchHistory();
    }

    public void sendInvite(String username) {
        if (data.getDatabase().containsKey(username)) {
            System.out.println("Sending game invite to: " + username);

            // Create and send data to the other client
            Data inviteData = new Data();
            inviteData.initializeUser(this.username, "", "");

            // Get the target user
            HashMap<String, Object> userData = data.getDatabase().get(username);
            User targetUser = (User) userData.get("User");

            // Create dummy client for the target user
            Client targetClient = new Client(username, "", targetUser.getServerIP(), targetUser.getPort());

            // Establish connection and send data
            networkManager.initializeConnection("invite_" + System.currentTimeMillis(),
                    this,
                    targetClient,
                    false,
                    0);
            networkManager.sendData(inviteData, this, targetClient);
        } else {
            System.out.println("User not found: " + username);
        }
    }

    public void recieveInvite(String usernamesend, String usernamerecieve) {
        if (usernamerecieve.equals(this.username)) {
            System.out.println("Received game invite from: " + usernamesend);
            // Logic to handle the invite (display to user, etc.)
        }
    }

    public void recieveInvite(String username) {
        System.out.println("Received game invite from: " + username);
        // Logic to handle the invite (display to user, etc.)
    }

    public void addFriend(String username) {
        if (data.getDatabase().containsKey(username)) {
            HashMap<String, Object> myUserData = data.getDatabase().get(this.username);
            HashMap<String, Object> friendUserData = data.getDatabase().get(username);

            if (myUserData != null && friendUserData != null) {
                User friendUser = (User) friendUserData.get("User");

                // Add to my friends list
                ArrayList<User> myFriends = (ArrayList<User>) myUserData.get("Friends");
                if (myFriends == null) {
                    myFriends = new ArrayList<>();
                    myUserData.put("Friends", myFriends);
                }

                // Check if already a friend
                boolean alreadyFriend = false;
                for (User friend : myFriends) {
                    if (friend.getUsername().equals(username)) {
                        alreadyFriend = true;
                        break;
                    }
                }

                if (!alreadyFriend) {
                    myFriends.add(friendUser);
                    System.out.println("Added " + username + " to friends list");

                    // Send a friend request to the other user
                    sendFriendRequest(username);
                } else {
                    System.out.println(username + " is already in your friends list");
                }
            }
        } else {
            System.out.println("User not found: " + username);
        }
    }

    private void sendFriendRequest(String username) {
        if (data.getDatabase().containsKey(username)) {
            HashMap<String, Object> friendUserData = data.getDatabase().get(username);

            if (friendUserData != null) {
                User myUser = (User) data.getDatabase().get(this.username).get("User");

                // Add to their friend requests list
                ArrayList<User> friendRequests = (ArrayList<User>) friendUserData.get("FriendRequests");
                if (friendRequests == null) {
                    friendRequests = new ArrayList<>();
                    friendUserData.put("FriendRequests", friendRequests);
                }

                // Check if request already exists
                boolean requestExists = false;
                for (User requester : friendRequests) {
                    if (requester.getUsername().equals(this.username)) {
                        requestExists = true;
                        break;
                    }
                }

                if (!requestExists) {
                    friendRequests.add(myUser);
                    System.out.println("Sent friend request to " + username);
                }
            }
        }
    }

    public void recieveFriendRequest(String username) {
        System.out.println("Received friend request from: " + username);

        // Here you would typically show UI to accept/decline
        // For this implementation, we'll auto-accept
        acceptFriendRequest(username);
    }

    public void acceptFriendRequest(String username) {
        if (data.getDatabase().containsKey(username)) {
            HashMap<String, Object> myUserData = data.getDatabase().get(this.username);

            if (myUserData != null) {
                ArrayList<User> friendRequests = (ArrayList<User>) myUserData.get("FriendRequests");
                ArrayList<User> friends = (ArrayList<User>) myUserData.get("Friends");

                if (friendRequests == null) {
                    friendRequests = new ArrayList<>();
                }

                if (friends == null) {
                    friends = new ArrayList<>();
                    myUserData.put("Friends", friends);
                }

                // Find the user in the requests list
                User requesterUser = null;
                for (User user : friendRequests) {
                    if (user.getUsername().equals(username)) {
                        requesterUser = user;
                        break;
                    }
                }

                if (requesterUser != null) {
                    // Remove from requests and add to friends
                    friendRequests.remove(requesterUser);
                    friends.add(requesterUser);
                    System.out.println("Accepted friend request from " + username);
                } else {
                    System.out.println("No friend request found from " + username);
                }
            }
        }
    }

    public void getRecord() {
        displayRecord();
    }

    public int getRank() {
        return rank;
    }

    public String changeName(String newUsername) {
        if (data.getDatabase().containsKey(newUsername)) {
            System.out.println("Username already taken: " + newUsername);
            return this.username;
        } else {
            // Get my user data
            HashMap<String, Object> myUserData = data.getDatabase().get(this.username);
            if (myUserData != null) {
                // Update username in User object
                User myUser = (User) myUserData.get("User");
                myUser.setUsername(newUsername);

                // Move data to new key in database
                data.getDatabase().put(newUsername, myUserData);
                data.getDatabase().remove(this.username);

                // Update local username
                String oldUsername = this.username;
                this.username = newUsername;
                this.playerId = newUsername;

                System.out.println("Username changed from " + oldUsername + " to " + newUsername);
                return newUsername;
            }
            return this.username;
        }
    }

    public void deleteAccount(String username, String password) {
        if (this.username.equals(username) && this.password.equals(password)) {
            // Remove from database
            data.getDatabase().remove(username);

            // Reset local data
            this.username = "";
            this.password = "";
            this.onlineStatus = networking.onlineStatus.OFFLINE;

            System.out.println("Account deleted: " + username);

            // Save changes to file
            Writer.writeToFile(data);
        } else {
            System.out.println("Invalid credentials for account deletion");
        }
    }

    public void logout(String username) {
        if (this.username.equals(username)) {
            this.onlineStatus = networking.onlineStatus.OFFLINE;
            System.out.println("Logged out: " + username);

            // Save user data to file
            Writer.writeToFile(data);
        } else {
            System.out.println("Cannot logout: username mismatch");
        }
    }

    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     *
     * Create a TemporaryPlayerClass (from matchmaking team's code) for stub and make that player join the queue
     */
    public void joinQueue() {
        TemporaryPlayerClass player = new TemporaryPlayerClass(new ArrayList<>(), playerId);
        server.addPlayerToQueue(player);
        this.onlineStatus = networking.onlineStatus.INGAME;
        System.out.println("Player " + playerId + " joined the queue");
    }

    /**
     * @pre - player joined a match
     * @post - the match detailed is returned and synced to the server
     * @param match- the match detail
     *
     */
    public void onMatchFound(Match match) {
        System.out.println("match found: " + match);
        // Update match history
        String matchDetails = match.getPlayerOne().getPlayerID() + " vs " + match.getPlayerTwo().getPlayerID();
        matchHistory.add(matchDetails);

        // Notify the server
        System.out.println("Match details synced with server");
    }

    /**
     * @pre - player exists
     * @post - player record displayed
     *
     */
    public void displayRecord() {
        Database.PlayerRecord record = database.getPlayerRecord(playerId);
        System.out.printf("Player %s: %d wins, %d losses, %d ties%n", playerId, record.wins, record.losses, record.ties);
    }

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public void requestTopPlayers(String gameType) {
        List<String> topPlayers = server.getTopPlayers(gameType);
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
        server.updatePlayerRecords(player1Id, player2Id, winnerId);
        System.out.println("Player records updated");
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player ranking from database
     */
    public void requestPlayerRanking(String playerId) {
        AbstractELORanking ranking = server.getPlayerRanking(playerId);
        System.out.println(playerId + " in ranked at " + ranking);
    }

    /**
     * @param playerId - the requested player id's ranking
     *
     * function to call the server method of getting player record from the database
     */
    public void requestPlayerRecord(String playerId) {
        Database.PlayerRecord record = server.getPlayerRecord(playerId);
        System.out.printf("%s: %d wins: %d, loss: %d tie: %n", playerId, record.wins, record.losses, record.ties);
    }
}