package gui;

import service.*;
import model.User;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private UserService userService;
    private ConnectionService connectionService;
    private PostService postService;
    private NotificationService notificationService;
    private JTextField nameField, emailField, professionField;
    private JPasswordField passwordField;

    public RegisterFrame(UserService us, ConnectionService cs, PostService ps, NotificationService ns) {
        this.userService = us;
        this.connectionService = cs;
        this.postService = ps;
        this.notificationService = ns;
        setTitle("Red Profesional - Registro");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10,10));
        JPanel title = new JPanel();
        title.setBackground(new Color(40,80,140));
        JLabel label = new JLabel("📝 Crear Cuenta", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setForeground(Color.WHITE);
        title.add(label);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        gbc.gridx=0; gbc.gridy=0; gbc.anchor=GridBagConstraints.EAST;
        center.add(new JLabel("Nombre:"), gbc);
        gbc.gridx=1; gbc.anchor=GridBagConstraints.WEST;
        nameField = new JTextField(15);
        center.add(nameField, gbc);

        gbc.gridx=0; gbc.gridy=1;
        center.add(new JLabel("Email:"), gbc);
        gbc.gridx=1;
        emailField = new JTextField(15);
        center.add(emailField, gbc);

        gbc.gridx=0; gbc.gridy=2;
        center.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx=1;
        passwordField = new JPasswordField(15);
        center.add(passwordField, gbc);

        gbc.gridx=0; gbc.gridy=3;
        center.add(new JLabel("Profesión:"), gbc);
        gbc.gridx=1;
        professionField = new JTextField(15);
        center.add(professionField, gbc);

        gbc.gridx=1; gbc.gridy=4; gbc.anchor=GridBagConstraints.CENTER;
        JButton register = new JButton("Registrarse");
        register.setBackground(new Color(40,80,140));
        register.setForeground(Color.WHITE);
        register.setFont(new Font("Arial", Font.BOLD, 14));
        register.setPreferredSize(new Dimension(150,40));
        register.addActionListener(e -> register());
        center.add(register, gbc);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        JButton back = new JButton("← Volver al Login");
        back.setBorderPainted(false);
        back.setForeground(new Color(40,80,140));
        back.addActionListener(e -> {
            new LoginFrame(userService, connectionService, postService, notificationService).setVisible(true);
            dispose();
        });
        bottom.add(back);
        add(bottom, BorderLayout.SOUTH);
    }

    private void register() {
        String name = nameField.getText();
        String email = emailField.getText();
        String pass = new String(passwordField.getPassword());
        String prof = professionField.getText();
        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || prof.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        User user = userService.register(name, email, pass, prof);
        if (user != null) {
            JOptionPane.showMessageDialog(this, "✅ Registro exitoso", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame(userService, connectionService, postService, notificationService).setVisible(true);
            dispose();
        }
    }
}