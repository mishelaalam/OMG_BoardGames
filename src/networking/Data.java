package networking;

import matchmaking.GameType;
import matchmaking.eloranking.*;
import matchmaking.leaderboard.PlayerData;
import utilities.User;

import java.util.*;

public class Data {
    private HashMap<String, HashMap<String, Object>> database;

    //Constructor, will create on loadup of game
    public Data() {
        this.database = new HashMap<String, HashMap<String, Object>>();
    }

    //This is the basis for the organization of the info storage. It is just user because we aren't storing game data in any capacity
    public void addUser(String username, String password, String email) {
        database.put(username, new HashMap<String, Object>());
        database.get(username).put("Connect4Rank", 0);
        database.get(username).put("Password", password);
        database.get(username).put("TicTacToeRank", 0);
        database.get(username).put("CheckersRank", 0);
        database.get(username).put("Elo", new ArrayList<AbstractELORanking>());
        //For this I am going to leave elo ranking like this for now we will need to figure out how to store these values later
        database.get(username).put("Friends", new ArrayList<User>());
        database.get(username).put("FriendRequests", new ArrayList<User>());
        database.get(username).put("Email", email);
        database.get(username).put("Invites", new ArrayList<User>());
        database.get(username).put("OnlinematchHistory", new HashMap<GameType, Queue<MatchResult>>(4));
        database.get(username).put("LocalmatchHistory", new HashMap<GameType, Queue<MatchResult>>(4));
        database.get(username).put("playerRecords", new HashMap<GameType, PlayerRecord>());
        database.get(username).put("OnlineStatus", onlineStatus.ONLINE);
    }

    public HashMap<String, HashMap<String, Object>> getDatabase() {
        return database;
    }

    public void setDatabase(HashMap<String, HashMap<String, Object>> database) {
        this.database = database;
    }
    // data will be stored in a hashmap with the unique player username (ID) as the key to search from the database


    // initialize the player

    // initialize the constructor for match result details
    public static class MatchResult {
        public final String player1Id; // will be username
        public final String player2Id; // will be username
        public final String winnerId; // will be username
        public final long timestamp;

        public MatchResult(String player1Id, String player2Id, String winnerId) {
            this.player1Id = player1Id;
            this.player2Id = player2Id;
            this.winnerId = winnerId;
            this.timestamp = 1;
        }
    }

    // initialize another constructor for the player record
    public static class PlayerRecord {
        public int wins;
        public int losses;
        public int ties;

        public PlayerRecord() {
            this.wins = 0;
            this.losses = 0;
            this.ties = 0;
        }
    }
}



