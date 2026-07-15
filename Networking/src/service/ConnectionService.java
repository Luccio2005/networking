package service;

import model.ConnectionRequest;
import structures.ListaEnlazada;
import model.ContactList;
import model.PendingList;

import java.io.Serializable;

public class ConnectionService implements Serializable {
    private ListaEnlazada adjacency = new ListaEnlazada();
    private ListaEnlazada pendingRequests = new ListaEnlazada();

    private transient UserService userService;

    public void setUserService(UserService userService) { this.userService = userService; }

    private ListaEnlazada getContactsList(int userId) {

        java.util.Iterator<Object> it = adjacency.iterator();

        while (it.hasNext()) {

            ContactList lista = (ContactList) it.next();

            if (lista.getUserId() == userId) {
                return lista.getContactos();
            }

        }

        ContactList nueva = new ContactList(userId);

        adjacency.insertarFinal(nueva);

        return nueva.getContactos();

    }

    private ListaEnlazada getPendingList(int userId) {

        java.util.Iterator<Object> it = pendingRequests.iterator();

        while (it.hasNext()) {

            PendingList lista = (PendingList) it.next();

            if (lista.getUserId() == userId) {
                return lista.getSolicitudes();
            }

        }

        PendingList nueva = new PendingList(userId);

        pendingRequests.insertarFinal(nueva);

        return nueva.getSolicitudes();

    }

    public void sendRequest(int fromId, int toId) {
        if (fromId == toId) { System.out.println("❌ No te puedes conectar a ti mismo."); return; }
        if (userService.findById(fromId) == null || userService.findById(toId) == null) {
            System.out.println("❌ Usuario no existe.");
            return;
        }
        // Verificar si ya son contactos
        ListaEnlazada contacts = getContactsList(fromId);
        java.util.Iterator<Object> it = contacts.iterator();
        while (it.hasNext()) {
            if ((int) it.next() == toId) {
                System.out.println("❌ Ya son contactos.");
                return;
            }
        }

        ConnectionRequest req = new ConnectionRequest(fromId, toId);
        getPendingList(toId).insertarFinal(req);
        System.out.println("📨 Solicitud enviada.");
    }

    public ListaEnlazada getPendingRequests(int userId) {
        return getPendingList(userId);
    }

    public void acceptRequest(int fromId, int toId) {
        ListaEnlazada pending = getPendingList(toId);
        java.util.Iterator<Object> it = pending.iterator();
        while (it.hasNext()) {
            ConnectionRequest req = (ConnectionRequest) it.next();
            if (req.getFromUserId() == fromId && req.getStatus().equals("PENDING")) {
                // Agregar conexión bidireccional
                getContactsList(fromId).insertarFinal(toId);
                getContactsList(toId).insertarFinal(fromId);
                req.setStatus("ACCEPTED");
                System.out.println("✅ Solicitud aceptada.");
                return;
            }
        }
        System.out.println("❌ Solicitud no encontrada.");
    }

    public ListaEnlazada getContacts(int userId) {
        return getContactsList(userId);
    }
}