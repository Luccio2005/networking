package model;

import java.io.Serializable;
import structures.ListaDobleEnlazada;

public class Timeline implements Serializable {

    private int userId;
    private ListaDobleEnlazada publicaciones;

    public Timeline(int userId) {
        this.userId = userId;
        this.publicaciones = new ListaDobleEnlazada();
    }

    public int getUserId() {
        return userId;
    }

    public ListaDobleEnlazada getPublicaciones() {
        return publicaciones;
    }
}