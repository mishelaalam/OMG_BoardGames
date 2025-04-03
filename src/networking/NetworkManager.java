package networking;
import java.util.ArrayList;
import java.util.HashMap;

public class NetworkManager {
    private ArrayList<Connection> connections = new ArrayList<>();
    private HashMap<String, ArrayList<Data>> messageQueue = new HashMap<>();

    public void initializeConnection(String connectionID, Client startPoint, Client endPoint, Boolean latency, Integer ping){
        // Check if connection already exists
        for (Connection conn : connections) {
            if (conn.getStartPoint().equals(startPoint) && conn.getEndPoint().equals(endPoint)) {
                System.out.println("Connection already exists between these clients");
                return;
            }
        }

        Connection newConnection = new Connection(connectionID, startPoint, endPoint, latency, ping);
        connections.add(newConnection);
        System.out.println("New connection created: " + connectionID);

        // Initialize message queue for this connection
        messageQueue.put(connectionID, new ArrayList<>());
    }

    public boolean isConnected(Client client1, Client client2){
        for(Connection connection : connections){
            if (connection.getEndPoint().equals(client2) && connection.getStartPoint().equals(client1)) {
                return true;
            }
        }
        return false;
    }

    public void sendData(Data data, Client startPoint, Client endPoint){
        if (isConnected(startPoint, endPoint)){
            System.out.println("Sending data from " + startPoint.username + " to " + endPoint.username);

            // Find the connection
            Connection connection = null;
            for (Connection conn : connections) {
                if (conn.getStartPoint().equals(startPoint) && conn.getEndPoint().equals(endPoint)) {
                    connection = conn;
                    break;
                }
            }

            if (connection != null) {
                String connectionID = connection.getConnectionID();

                // Add data to message queue
                ArrayList<Data> queue = messageQueue.get(connectionID);
                if (queue != null) {
                    queue.add(data);
                }

                // If there's latency, simulate delay
                if (connection.getLatency()) {
                    System.out.println("Connection has latency. Processing with delay...");
                    processWithLatency(connectionID, data, endPoint);
                } else {
                    // Process immediately
                    processData(data, endPoint);
                }
            }
        } else {
            System.out.println("Not connected. Cannot send data.");

            // Try to establish connection
            initializeConnection("auto_" + System.currentTimeMillis(), startPoint, endPoint, false, 0);
            sendData(data, startPoint, endPoint);
        }
    }

    private void processWithLatency(String connectionID, Data data, Client endPoint) {
        // Simulate network latency
        new Thread(() -> {
            try {
                // Get the connection to determine ping
                Connection connection = null;
                for (Connection conn : connections) {
                    if (conn.getConnectionID().equals(connectionID)) {
                        connection = conn;
                        break;
                    }
                }

                if (connection != null) {
                    // Sleep for ping milliseconds
                    Thread.sleep(connection.getPing());

                    // Process the data
                    processData(data, endPoint);

                    // Remove from queue
                    ArrayList<Data> queue = messageQueue.get(connectionID);
                    if (queue != null && !queue.isEmpty()) {
                        queue.remove(0);
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("Error processing with latency: " + e.getMessage());
            }
        }).start();
    }

    private void processData(Data data, Client endPoint) {
        // Process the received data
        System.out.println("Processing data for client: " + endPoint.username);

        // Check if this is an invite message
        HashMap<String, HashMap<String, Object>> database = data.getDatabase();
        for (String sender : database.keySet()) {
            // Handle game invite
            //endPoint.recieveInvite(sender); Commented this out because idk what this does and it is erroring currently

            // Handle friend request
            // Assuming the data structure contains info about the type of message
            if (database.get(sender).containsKey("FriendRequest")) {
                endPoint.recieveFriendRequest(sender);
            }
        }
    }

    public void disConnect(String connectionID){
        Connection toRemove = null;
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID)){
                toRemove = connection;
                break;
            }
        }

        if (toRemove != null) {
            connections.remove(toRemove);
            messageQueue.remove(connectionID);
            System.out.println("Connection disconnected: " + connectionID);
        } else {
            System.out.println("Connection not found: " + connectionID);
        }
    }

    public void handleLatency(String connectionID){
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID) && connection.getLatency().equals(true)) {
                System.out.println("Managing latency for connection: " + connectionID);

                // Process any pending messages in the queue
                ArrayList<Data> queue = messageQueue.get(connectionID);
                if (queue != null && !queue.isEmpty()) {
                    // Process in order (FIFO)
                    Data nextData = queue.get(0);
                    processWithLatency(connectionID, nextData, connection.getEndPoint());
                }
            } else if (connection.getConnectionID().equals(connectionID)) {
                System.out.println("No latency for connection: " + connectionID);
            }
        }
    }

    public boolean checkLatency(String connectionID){
        for(Connection connection : connections){
            if (connection.getConnectionID().equals(connectionID) && connection.getLatency().equals(true))
                return true;
        }
        return false;
    }

    public ArrayList<Connection> getConnections(){
        return connections;
    }

    public int getQueueSize(String connectionID) {
        ArrayList<Data> queue = messageQueue.get(connectionID);
        return queue != null ? queue.size() : 0;
    }
}