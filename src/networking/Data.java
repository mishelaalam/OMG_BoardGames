package networking;

import matchmaking.eloranking.*;
import utilities.User;

import java.util.ArrayList;
import java.util.HashMap;

public class Data {
    HashMap<String, HashMap<String, Object>> database;
    //Constructor, will create on loadup of game
    public Data(){
        this.database = new HashMap<String, HashMap<String, Object>>();
    }
    //This is the basis for the organization of the info storage. It is just user because we aren't storing game data in any capacity
    public void initializeUser(String username, String password, String email){
        database.put(username, new HashMap<String, Object>());
        database.get(username).put("Connect4Rank", 0);
        database.get(username).put("TicTacToeRank", 0);
        database.get(username).put("CheckersRank", 0);
        database.get(username).put("Elo", new ArrayList<AbstractELORanking>());
        //For this I am going to leave elo ranking like this for now we will need to figure out how to store these values later
        database.get(username).put("Friends", new ArrayList<User>());
        database.get(username).put("FriendRequests", new ArrayList<User>());
        database.get(username).put("Email", email);
    }
    public HashMap<String, HashMap<String, Object>> getDatabase(){
        return database;
    }
    public void setDatabase(HashMap<String, HashMap<String, Object>> database){
        this.database = database;
    }
}
