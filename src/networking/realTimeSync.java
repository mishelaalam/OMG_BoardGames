package networking;
import java.util.*;
public class realTimeSync {
    ArrayList<String> conflict;

    //Constructors
    public realTimeSync() {
        this.conflict = new ArrayList<String>();
    }

    public void syncGameData() {
        return;
    }
    public void syncUserData() {
        return;
    }
    public Boolean isSynced() {
        return conflict.isEmpty();          //If conflict is empty, data should be synced
    }

    public void startListening(){
        return;
    }
    public void stopListening(){
        return;
    }
    public void resolveConflict(ArrayList<String> conflict){
        return;
    }
}