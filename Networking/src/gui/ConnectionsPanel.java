package gui;

import model.*;
import service.*;
import structures.ListaEnlazada;
import structures.ListaDobleEnlazada;
import javax.swing.*;
import java.awt.*;
import structures.ColaArray;

public class ConnectionsPanel extends JPanel {
    private User currentUser;
    private UserService userService;
    private ConnectionService connectionService;
    private NotificationService notificationService;
    private JTextArea contactsArea, pendingArea, searchResultsArea, historyArea;
    private JTextField searchField;
    private ColaArray historialBusquedas = new ColaArray(20);

    public ConnectionsPanel(User user, UserService us, ConnectionService cs, NotificationService ns) {
        this.currentUser = user;
        this.userService = us;
        this.connectionService = cs;
        this.notificationService = ns;
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        initComponents();
        refreshData();
    }

    private void initComponents() {
        JPanel top = new JPanel(new GridLayout(2,2,10,10));
        top.setBorder(BorderFactory.createTitledBorder("Acciones"));

        JPanel searchP = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchP.add(new JLabel("Buscar:"));
        searchField = new JTextField(12);
        searchP.add(searchField);
        JButton searchBtn = new JButton("🔍");
        searchBtn.addActionListener(e -> searchUsers());
        searchP.add(searchBtn);
        top.add(searchP);

        JPanel sendP = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JTextField sendField = new JTextField(8);
        sendP.add(new JLabel("ID:"));
        sendP.add(sendField);
        JButton sendBtn = new JButton("📨 Enviar");
        sendBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(sendField.getText());
                connectionService.sendRequest(currentUser.getId(), id);
                notificationService.notifyUser(id, "Solicitud de " + currentUser.getName(), "CONNECTION");
                refreshData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        sendP.add(sendBtn);
        top.add(sendP);

        JPanel acceptP = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JTextField acceptField = new JTextField(8);
        acceptP.add(new JLabel("ID emisor:"));
        acceptP.add(acceptField);
        JButton acceptBtn = new JButton("✅ Aceptar");
        acceptBtn.addActionListener(e -> {
            try {
                int fromId = Integer.parseInt(acceptField.getText());
                connectionService.acceptRequest(fromId, currentUser.getId());
                notificationService.notifyUser(fromId, currentUser.getName() + " aceptó tu solicitud", "ACCEPTED");
                refreshData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        acceptP.add(acceptBtn);
        top.add(acceptP);

        JButton refreshBtn = new JButton("🔄 Recargar");
        refreshBtn.addActionListener(e -> refreshData());
        top.add(refreshBtn);
        add(top, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(400);

        JPanel left = new JPanel(new GridLayout(2,1,10,10));
        contactsArea = new JTextArea();
        contactsArea.setEditable(false);
        contactsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane contactsSc = new JScrollPane(contactsArea);
        contactsSc.setBorder(BorderFactory.createTitledBorder("🤝 Mis Contactos"));
        left.add(contactsSc);

        pendingArea = new JTextArea();
        pendingArea.setEditable(false);
        pendingArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane pendingSc = new JScrollPane(pendingArea);
        pendingSc.setBorder(BorderFactory.createTitledBorder("📨 Solicitudes Pendientes"));
        left.add(pendingSc);
        split.setLeftComponent(left);

        JPanel right = new JPanel(new GridLayout(2,1,5,5));

        searchResultsArea = new JTextArea();
        searchResultsArea.setEditable(false);
        searchResultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane searchSc = new JScrollPane(searchResultsArea);
        searchSc.setBorder(BorderFactory.createTitledBorder("🔍 Resultado Actual"));

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane historySc = new JScrollPane(historyArea);
        historySc.setBorder(BorderFactory.createTitledBorder("🕘 Historial de búsquedas"));

        right.add(searchSc);
        right.add(historySc);

        split.setRightComponent(right);

        add(split, BorderLayout.CENTER);
    }

    private void refreshData() {
        // Contactos
        StringBuilder sb = new StringBuilder();
        ListaEnlazada contacts = connectionService.getContacts(currentUser.getId());
        if (contacts.isEmpty()) sb.append("No tienes contactos.\n");
        else {
            java.util.Iterator<Object> it = contacts.iterator();
            while (it.hasNext()) {
                int id = (int) it.next();
                User u = userService.findById(id);
                if (u != null) sb.append("ID: ").append(id).append(" | ").append(u.getName())
                        .append(" (").append(u.getProfession()).append(")\n");
            }
        }
        contactsArea.setText(sb.toString());

        // Pendientes
        sb = new StringBuilder();
        ListaEnlazada pending = connectionService.getPendingRequests(currentUser.getId());
        if (pending.isEmpty()) sb.append("No hay solicitudes.\n");
        else {
            java.util.Iterator<Object> it = pending.iterator();
            while (it.hasNext()) {
                ConnectionRequest req = (ConnectionRequest) it.next();
                User from = userService.findById(req.getFromUserId());
                if (from != null) sb.append("De: ").append(from.getName()).append(" (ID: ").append(from.getId()).append(")\n");
            }
        }
        pendingArea.setText(sb.toString());
    }

    private void searchUsers() {
        String query = searchField.getText();
        historialBusquedas.enqueue(query);
        actualizarHistorial();
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un nombre", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        ListaEnlazada results = userService.searchByName(query);
        if (results.isEmpty()) sb.append("No se encontraron usuarios.\n");
        else {
            java.util.Iterator<Object> it = results.iterator();
            while (it.hasNext()) {
                User u = (User) it.next();
                sb.append("ID: ").append(u.getId()).append(" | ").append(u.getName())
                        .append(" | ").append(u.getProfession()).append("\n");
            }
        }
        searchResultsArea.setText(sb.toString());
    }
    private void actualizarHistorial() {
        historyArea.setText(historialBusquedas.toString());
    }
}