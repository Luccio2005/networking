package gui;

import model.Notification;
import model.User;
import service.NotificationService;
import structures.ListaDobleEnlazada;

import javax.swing.*;
import java.awt.*;

public class NotificationsPanel extends JPanel {

    private User currentUser;
    private NotificationService notificationService;

    private JTextArea unreadArea;
    private JTextArea historyArea;

    private boolean ordenInverso = false;

    public NotificationsPanel(User user, NotificationService ns) {
        this.currentUser = user;
        this.notificationService = ns;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initComponents();
        refreshNotifications();
    }

    private void initComponents() {

        // Panel superior para el botón
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton cambiarOrden = new JButton("↕ Cambiar orden");
        cambiarOrden.addActionListener(e -> {
            ordenInverso = !ordenInverso;
            refreshNotifications();
        });

        topPanel.add(cambiarOrden);
        add(topPanel, BorderLayout.NORTH);

        // Panel central con las dos áreas
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        // Notificaciones no leídas
        unreadArea = new JTextArea();
        unreadArea.setEditable(false);
        unreadArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane unreadSc = new JScrollPane(unreadArea);
        unreadSc.setBorder(
                BorderFactory.createTitledBorder("🔔 No Leídas")
        );

        centerPanel.add(unreadSc);

        // Historial
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane historySc = new JScrollPane(historyArea);
        historySc.setBorder(
                BorderFactory.createTitledBorder("📜 Historial")
        );

        centerPanel.add(historySc);

        add(centerPanel, BorderLayout.CENTER);
    }

    public void refreshNotifications() {

        // Notificaciones no leídas
        StringBuilder sb = new StringBuilder();

        ListaDobleEnlazada unread =
                notificationService.getUnreadNotifications(currentUser.getId());

        if (unread.isEmpty()) {
            sb.append("✨ ¡No hay notificaciones nuevas!\n");
        } else {

            java.util.Iterator<Object> it;

            if (ordenInverso) {
                it = unread.reverseIterator();
            } else {
                it = unread.iterator();
            }

            while (it.hasNext()) {

                Notification n = (Notification) it.next();

                sb.append("🔔 ")
                        .append(n.getMessage())
                        .append("\n   ")
                        .append(n.getTimestamp())
                        .append(" | Tipo: ")
                        .append(n.getType())
                        .append("\n\n");
            }
        }

        unreadArea.setText(sb.toString());

        // Historial completo
        sb = new StringBuilder();

        ListaDobleEnlazada history =
                notificationService.getHistory(currentUser.getId());

        if (history.isEmpty()) {
            sb.append("Historial vacío.\n");
        } else {

            java.util.Iterator<Object> it;

            if (ordenInverso) {
                it = history.reverseIterator();
            } else {
                it = history.iterator();
            }

            while (it.hasNext()) {

                Notification n = (Notification) it.next();

                sb.append(n.isRead() ? "📖 " : "🔔 ")
                        .append(n.getMessage())
                        .append("\n   ")
                        .append(n.getTimestamp())
                        .append(" | ")
                        .append(n.getType())
                        .append(n.isRead()
                                ? " [Leída]"
                                : " [No leída]")
                        .append("\n\n");
            }
        }

        historyArea.setText(sb.toString());
    }
}