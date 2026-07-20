package service;

import model.Notification;
import structures.ListaDobleEnlazada;
import model.UnreadNotifications;
import model.NotificationHistory;
import structures.ColaListaEnlazada;
import structures.ListaEnlazada;

import java.io.Serializable;

public class NotificationService implements Serializable {
    private ListaEnlazada unreadMap = new ListaEnlazada();
    private ListaEnlazada historyMap = new ListaEnlazada();
    private int nextId = 1;

    private ColaListaEnlazada getUnreadQueue(int userId) {

        java.util.Iterator<Object> it = unreadMap.iterator();

        while (it.hasNext()) {

            UnreadNotifications u = (UnreadNotifications) it.next();

            if (u.getUserId() == userId) {
                return u.getCola();
            }

        }

        UnreadNotifications nueva = new UnreadNotifications(userId);

        unreadMap.insertarFinal(nueva);

        return nueva.getCola();

    }

    private ListaDobleEnlazada getHistoryList(int userId) {

        java.util.Iterator<Object> it = historyMap.iterator();

        while (it.hasNext()) {

            NotificationHistory h = (NotificationHistory) it.next();

            if (h.getUserId() == userId) {
                return h.getHistorial();
            }

        }

        NotificationHistory nueva = new NotificationHistory(userId);

        historyMap.insertarFinal(nueva);

        return nueva.getHistorial();

    }

    public void notifyUser(int userId, String message, String type) {

        Notification notif = new Notification(nextId++, userId, message, type);

        // Cola de notificaciones no leídas
        getUnreadQueue(userId).enqueue(notif);

        // Historial
        getHistoryList(userId).insertarInicio(notif);

        System.out.println(" Notificación enviada exitosa.");

    }

    public ListaDobleEnlazada getUnreadNotifications(int userId) {

        ColaListaEnlazada cola = getUnreadQueue(userId);

        ListaDobleEnlazada resultado = new ListaDobleEnlazada();

        while (!cola.isEmpty()) {

            Notification n = (Notification) cola.dequeue();

            n.setRead(true);

            resultado.insertarFinal(n);

        }

        return resultado;

    }

    public ListaDobleEnlazada getHistory(int userId) {

        return getHistoryList(userId);

    }
}