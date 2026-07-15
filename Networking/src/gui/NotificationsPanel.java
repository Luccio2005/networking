package gui;

import model.*;
import service.NotificationService;
import structures.ListaDobleEnlazada;
import javax.swing.*;
import java.awt.*;

public class NotificationsPanel extends JPanel {
    private User currentUser;
    private NotificationService notificationService;
    private JTextArea unreadArea, historyArea;

    public NotificationsPanel(User user, NotificationService ns) {
        this.currentUser = user;
        this.notificationService = ns;
        setLayout(new GridLayout(2,1,10,10));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        initComponents();
        refreshNotifications();
    }

    private void initComponents() {
        unreadArea = new JTextArea();
        unreadArea.setEditable(false);
        unreadArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane unreadSc = new JScrollPane(unreadArea);
        unreadSc.setBorder(BorderFactory.createTitledBorder("🔔 No Leídas"));
        unreadSc.setBackground(new Color(255,255,240));
        add(unreadSc);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane historySc = new JScrollPane(historyArea);
        historySc.setBorder(BorderFactory.createTitledBorder("📜 Historial"));
        add(historySc);
    }

    public void refreshNotifications() {
        StringBuilder sb = new StringBuilder();
        ListaDobleEnlazada unread = notificationService.getUnreadNotifications(currentUser.getId());
        if (unread.isEmpty()) sb.append("✨ ¡No hay notificaciones nuevas!\n");
        else {
            java.util.Iterator<Object> it = unread.iterator();
            while (it.hasNext()) {
                Notification n = (Notification) it.next();
                sb.append("🔔 ").append(n.getMessage())
                        .append("\n   ").append(n.getTimestamp())
                        .append(" | Tipo: ").append(n.getType()).append("\n\n");
            }
        }
        unreadArea.setText(sb.toString());

        sb = new StringBuilder();
        ListaDobleEnlazada history = notificationService.getHistory(currentUser.getId());
        if (history.isEmpty()) sb.append("Historial vacío.\n");
        else {
            java.util.Iterator<Object> it = history.iterator();
            while (it.hasNext()) {
                Notification n = (Notification) it.next();
                sb.append(n.isRead() ? "📖 " : "🔔 ")
                        .append(n.getMessage())
                        .append("\n   ").append(n.getTimestamp())
                        .append(" | ").append(n.getType())
                        .append(n.isRead() ? " [Leída]" : " [No leída]")
                        .append("\n\n");
            }
        }
        historyArea.setText(sb.toString());
    }
}