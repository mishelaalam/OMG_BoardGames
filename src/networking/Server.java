package networking;
import java.util.*;
import matchmaking.*;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.*;
import utilities.User;

public class Server {
    private AbstractSkillBasedMatchmaking matchmakingSystem;
    private Queue<User> playerQueue;
    private ArrayList<Match> activeMatches;
    private networking.Data data;
    String ip;
    int port;
    ArrayList<Client> clients;
    HashMap<String,String> AllGames;

    // initialize match and player queue constructor (here or database?)
    public Server(String ip) {
        this.ip = "testIP";
        this.port = 1;
        this.clients = new ArrayList<Client>();
        this.AllGames = new HashMap<>();
        this.playerQueue = new LinkedList<>();
        this.activeMatches = new ArrayList<>();
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public void initializeUsers(){
        int port = 1;
        String newip = "testIP";
        HashMap<String, HashMap<String, Object>> database = data.getDatabase();
        for(String username: database.keySet()){
            User user = new User(username, (String) database.get(username).get("Email"), (String) database.get(username).get("Password"), newip, port, (ArrayList<AbstractELORanking>) database.get(username).get("Elo"), new HashMap<String, MatchRequest>());
        }
    }

    public void initServer(int port){
        this.port = port;
    }

    public void sendClient(Client client, Data packet) {
        if (clients.contains(client)) {
            client.setData(packet);
        } else {
            //display error message
        }
    }

    public networking.Data receiveClient(){
        networking.Data packet = data;
        return packet;
    }


    public Boolean clientConnection(){
        System.out.println("Checking client connection...");
        return !clients.isEmpty();
    }



    /**
     * @pre - player is initialized
     * @post - player is in the matchmaking queue
     * @param player - the initialized player object
     *
     * this function is for adding the player to the queue using addPlayer method
     */
    public void addPlayerToQueue(User player) {
        matchmakingSystem.addPlayer(player);
        processMatchmaking();
    }

    /**
     * @pre - player is in the matchmaking queue
     * @post - player no longer in matchmaking queue (is now playing/matched)
     *
     * function to process the queue (based heavily from abstract matchmaking class)
     */
    private void processMatchmaking() {
        int threshold = 100; // can be changed (just thought 100 is a good starting point)
        while (!playerQueue.isEmpty()) {
            User player = matchmakingSystem.removePlayer();
            boolean matchFound = matchmakingSystem.findMatch(player, threshold);

            if (matchFound) {
                Match latestMatch = activeMatches.get(activeMatches.size() - 1);
                
                 // this might have error since temporaryPlayerClass in matchmaking is out of date
            }
        }
    }

    /**
     * @param gameType the game type
     * @return a list of player id (the top players of specified game type)
     *
     * this function is a getter for getting the top 10 player on the leaderboard (mainly for UI)
     */
    public ArrayList<AbstractELORanking> getPlayersRankings(String gameType, Client client) {
        ArrayList<AbstractELORanking> storage = new ArrayList<>();
        for(String username: data.getDatabase().keySet()){
            storage.add((AbstractELORanking) data.getDatabase().get(username).get("Elo"));
        }
        return storage;
    }

    /**
     * @param player1Id - the player 1s id
     * @param player2Id - the player 1s id
     * @param winnerId - the player 1s id
     * @post the player record is updated
     *
     * function to update the player record from database
     */
    public void updatePlayerRecords(String player1Id, String player2Id, String winnerId) {
        updatePlayerRecords(player1Id, player2Id, winnerId);
    }

    /**
     * @param client - the client of the requested player
     * @return the player ranking of said player
     *
     * function to get the player ranking from database to be used by client
     */
    public AbstractELORanking getPlayerRanking(Client client) {
        return (AbstractELORanking) data.getDatabase().get(client.user.getUsername()).get("Elo");
    }

    /**
     * @param playerId - the requested player id's ranking
     * @return the player record of said player
     *
     * function to get the player record from database to be used by client
     */
    public networking.Data.PlayerRecord getPlayerRecord(String playerId) {
        Client client = clients.getFirst();
       return client.displayRecord();
    }
}