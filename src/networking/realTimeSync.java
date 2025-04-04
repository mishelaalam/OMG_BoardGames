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


    public void syncData() {
        HashMap<String, HashMap<String, Object>> userData = database.getDatabase();
        // GUI can take this so they can display everything
    }
    public Boolean isSynced() {
        if (conflict.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public void startListening(){
        this.isListening = true;

        while (isListening) {
            // just simulating that we are listening for changes
            try {
                Thread.sleep(5000); // run the sync functions every 5 seconds
                syncData();
            } catch (InterruptedException e) {
                isListening = false;
            }
        }
    }
    public void stopListening(){
        this.isListening = false;
    }
    public void resolveConflict(ArrayList<String> conflict){

        for (String issue : conflict) {
            System.out.println("Conflict detected: " + issue);
            if (isListening) {
                System.out.println("Conflict resolved for: " + issue);
            }
        }
        this.conflict.clear(); // Assume conflicts are resolved
    }
}
