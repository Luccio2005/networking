package model;

import java.io.Serializable;
import structures.ListaEnlazada;

public class ContactList implements Serializable {

    private int userId;
    private ListaEnlazada contactos;

    public ContactList(int userId) {
        this.userId = userId;
        this.contactos = new ListaEnlazada();
    }

    public int getUserId() {
        return userId;
    }

    public ListaEnlazada getContactos() {
        return contactos;
    }
}