package model;

import java.io.Serializable;
import java.util.Date;

public class Notification implements Serializable, Comparable<Notification> {
    private int id, userId;
    private String message, type;
    private Date timestamp;
    private boolean read;

    public Notification(int id, int userId, String message, String type) {
        this.id = id;
        this.userId = userId;
        this.message = message;
        this.type = type;
        this.timestamp = new Date();
        this.read = false;
    }

    // Getters y setters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getMessage() { return message; }
    public String getType() { return type; }
    public Date getTimestamp() { return timestamp; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }

    @Override
    public int compareTo(Notification o) {
        return o.timestamp.compareTo(this.timestamp); // más reciente primero
    }

    @Override
    public String toString() {
        return (read ? "[Leída] " : "[Nueva] ") + message + " (" + timestamp + ")";
    }
}