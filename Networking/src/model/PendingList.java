package model;

import java.io.Serializable;
import structures.ListaEnlazada;

public class PendingList implements Serializable {

    private int userId;
    private ListaEnlazada solicitudes;

    public PendingList(int userId) {
        this.userId = userId;
        this.solicitudes = new ListaEnlazada();
    }

    public int getUserId() {
        return userId;
    }

    public ListaEnlazada getSolicitudes() {
        return solicitudes;
    }
}