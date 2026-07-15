package gui;

import service.*;
import model.User;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private User currentUser;
    private UserService userService;
    private ConnectionService connectionService;
    private PostService postService;
    private NotificationService notificationService;

    public MainFrame(UserService us, ConnectionService cs, PostService ps, NotificationService ns, User user) {
        this.userService = us;
        this.connectionService = cs;
        this.postService = ps;
        this.notificationService = ns;
        this.currentUser = user;

        setTitle("🔗 Red Profesional - " + user.getName());
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(40,80,140));
        top.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        JLabel welcome = new JLabel("👋 Bienvenido, " + currentUser.getName());
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        welcome.setForeground(Color.WHITE);
        top.add(welcome, BorderLayout.WEST);

        JButton logout = new JButton("Cerrar Sesión");
        logout.setBackground(Color.WHITE);
        logout.setForeground(new Color(40,80,140));
        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "¿Cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                DataStore.save(userService, connectionService, postService, notificationService);
                new LoginFrame(userService, connectionService, postService, notificationService).setVisible(true);
                dispose();
            }
        });
        top.add(logout, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("👤 Perfil", new ProfilePanel(currentUser, userService));
        tabs.addTab("🤝 Conexiones", new ConnectionsPanel(currentUser, userService, connectionService, notificationService));
        tabs.addTab("📝 Publicaciones", new PostsPanel(currentUser, userService, postService, notificationService));
        tabs.addTab("🔔 Notificaciones", new NotificationsPanel(currentUser, notificationService));
        add(tabs, BorderLayout.CENTER);
    }
}