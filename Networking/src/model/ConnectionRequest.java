package model;

import java.io.Serializable;

public class ConnectionRequest implements Serializable {
    private int fromUserId, toUserId;
    private String status; // PENDING, ACCEPTED, REJECTED

    public ConnectionRequest(int from, int to) {
        this.fromUserId = from;
        this.toUserId = to;
        this.status = "PENDING";
    }

    public int getFromUserId() { return fromUserId; }
    public int getToUserId() { return toUserId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}