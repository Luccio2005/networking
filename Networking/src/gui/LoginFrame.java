package gui;

import service.*;
import model.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private UserService userService;
    private ConnectionService connectionService;
    private PostService postService;
    private NotificationService notificationService;
    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginFrame(UserService us, ConnectionService cs, PostService ps, NotificationService ns) {
        this.userService = us;
        this.connectionService = cs;
        this.postService = ps;
        this.notificationService = ns;
        setTitle("Red Profesional - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10,10));
        JPanel title = new JPanel();
        title.setBackground(new Color(40,80,140));
        JLabel label = new JLabel("🔗 Red Profesional", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.WHITE);
        title.add(label);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx=0; gbc.gridy=0; gbc.anchor=GridBagConstraints.EAST;
        center.add(new JLabel("Email:"), gbc);
        gbc.gridx=1; gbc.anchor=GridBagConstraints.WEST;
        emailField = new JTextField(15);
        center.add(emailField, gbc);

        gbc.gridx=0; gbc.gridy=1;
        center.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx=1;
        passwordField = new JPasswordField(15);
        center.add(passwordField, gbc);

        gbc.gridx=1; gbc.gridy=2; gbc.anchor=GridBagConstraints.CENTER;
        JButton login = new JButton("Iniciar Sesión");
        login.setBackground(new Color(40,80,140));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.setPreferredSize(new Dimension(150,40));
        login.addActionListener(e -> login());
        center.add(login, gbc);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        JButton register = new JButton("¿No tienes cuenta? Regístrate");
        register.setBorderPainted(false);
        register.setForeground(new Color(40,80,140));
        register.addActionListener(e -> {
            new RegisterFrame(userService, connectionService, postService, notificationService).setVisible(true);
            dispose();
        });
        bottom.add(register);
        add(bottom, BorderLayout.SOUTH);
    }

    private void login() {
        String email = emailField.getText();
        String pass = new String(passwordField.getPassword());
        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        User user = userService.login(email, pass);
        if (user != null) {
            JOptionPane.showMessageDialog(this, "✅ Bienvenido " + user.getName(), "Éxito", JOptionPane.INFORMATION_MESSAGE);
            new MainFrame(userService, connectionService, postService, notificationService, user).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}