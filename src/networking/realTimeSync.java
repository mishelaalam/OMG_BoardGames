package networking;
import java.util.*;
public class realTimeSync {
    ArrayList<String> conflict;
    private Data database;
    private boolean isListening;


    //Constructors
    public realTimeSync() {
        this.conflict = new ArrayList<String>();
    }

    public void syncGameData() {
        System.out.println("Syncing game data...");
        // game data is not collected, so we can't really sync it?
    }

    public void syncUserData() {
        System.out.println("Syncing game data...");
        HashMap<String, HashMap<String, Object>> userData = database.getDatabase();
        // GUI can take this so they can display everything
    }
    public Boolean isSynced() {
        if (conflict.isEmpty()) {
            System.out.println("All data is synchronized.");
            return true;
        } else {
            System.out.println("Conflicts detected: data is not fully synchronized.");
            return false;
        }
    }

    public void startListening(){
        this.isListening = true;
        System.out.println("Real-time sync started...");

        while (isListening) {
            // just simulating that we are listening for changes
            try {
                Thread.sleep(5000); // run the sync functions every 5 seconds
                syncGameData();
                syncUserData();
            } catch (InterruptedException e) {
                System.out.println("Sync interrupted.");
                isListening = false;
            }
        }
    }
    public void stopListening(){
        this.isListening = false;
        System.out.println("Real-time sync stopped.");
    }
    public void resolveConflict(ArrayList<String> conflict){
        System.out.println("Resolving conflicts...");

        for (String issue : conflict) {
            System.out.println("Conflict detected: " + issue);
            if (isListening) {
                System.out.println("Conflict resolved for: " + issue);
            }
        }
        this.conflict.clear(); // Assume conflicts are resolved
    }
}
