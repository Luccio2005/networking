package model;

import java.io.Serializable;
import structures.ListaDobleEnlazada;

public class NotificationHistory implements Serializable {

    private int userId;
    private ListaDobleEnlazada historial;

    public NotificationHistory(int userId) {
        this.userId = userId;
        this.historial = new ListaDobleEnlazada();
    }

    public int getUserId() {
        return userId;
    }

    public ListaDobleEnlazada getHistorial() {
        return historial;
    }
}
