package networking;
import java.util.*;
import matchmaking.*;

public class Database {
    //data will be stored in a hashmap with the unique player username (or ID for now) as the key to search
    private final Map<Integer, String> data = new HashMap<>();

    // store the data given by the server
    public void setData(int key, String value) {
        data.put(key, value);
    }

    // get the data from database
    public String getData(int key) {
        return data.getOrDefault(key, "error 404: user not found");
    }
}
