package networking;

public class Connection {
    private String connectionID;
    private Client startPoint;
    private Client endPoint;
    private Boolean latency;
    private Integer ping;

    public Connection(String connectionID, Client startPoint, Client endPoint, Boolean latency, Integer ping) {
        this.connectionID = connectionID;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.latency = latency;
        this.ping = ping;
    }

    public String getConnectionID() {
        return connectionID;
    }

    public Client getStartPoint() {
        return startPoint;
    }

    public Client getEndPoint() {
        return endPoint;
    }
    public Boolean getLatency() {
        return latency;
    }
    public Integer getPing() {
        return ping;
    }

}
