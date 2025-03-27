package networking;
import java.util.ArrayList;
public class NetworkManager {
    private ArrayList<Connection> connections = new ArrayList<>();
    public void initializeConnection(String connectionID, Client startPoint, Client endPoint, Boolean latency, Integer ping){
        Connection newConnection = new Connection(connectionID, startPoint, endPoint, latency, ping);
        connections.add(newConnection);
        System.out.println("New connection created");
    }

    public boolean isConnected(Client client1, Client client2){
        for(Connection connection : connections){
            if (connection.getEndPoint().equals(client2) && connection.getStartPoint().equals(client1)) {
                return true;
            }
        }
        return false;

    }
    public void sendData(String data, Client startPoint, Client endPoint){
        if (isConnected(startPoint, endPoint)){
            System.out.println("Sending data");
        }
        else {
            System.out.println("Not connected");
        }
    }

    public void disConnect(String connectionID){
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID)){
                connections.remove(connection);
                break;
            }
        }
        System.out.println("Disconnected");
    }
    public void handleLatency(String connectionID){
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID) && connection.getLatency().equals(true)) System.out.println("Latency handled");
            else System.out.println("No latency");
        }
    }

    public boolean checkLatency(String connectionID){
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID) && connection.getLatency().equals(true)) return true;
        }
        return false;
    }
    public ArrayList<Connection> getConnections(){
        return connections;
    }
}
