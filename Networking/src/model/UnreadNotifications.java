package model;

import java.io.Serializable;
import structures.ColaListaEnlazada;

public class UnreadNotifications implements Serializable {

    private int userId;
    private ColaListaEnlazada cola;

    public UnreadNotifications(int userId) {
        this.userId = userId;
        this.cola = new ColaListaEnlazada();
    }

    public int getUserId() {
        return userId;
    }

    public ColaListaEnlazada getCola() {
        return cola;
    }
}