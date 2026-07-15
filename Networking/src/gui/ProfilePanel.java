package gui;

import model.User;
import service.UserService;
import javax.swing.*;
import java.awt.*;
import structures.PilaArray;

public class ProfilePanel extends JPanel {
    private User currentUser;
    private UserService userService;
    private JLabel nameLabel, emailLabel, professionLabel;
    private PilaArray historialCambios = new PilaArray(20);

    public ProfilePanel(User user, UserService us) {
        this.currentUser = user;
        this.userService = us;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        initComponents();
    }

    private void initComponents() {
        JPanel info = new JPanel(new GridBagLayout());
        info.setBorder(BorderFactory.createTitledBorder("📋 Mi Perfil"));
        info.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx=0; gbc.gridy=0;
        info.add(new JLabel("ID:"), gbc);
        gbc.gridx=1;
        info.add(new JLabel(String.valueOf(currentUser.getId())), gbc);

        gbc.gridx=0; gbc.gridy=1;
        info.add(new JLabel("Nombre:"), gbc);
        gbc.gridx=1;
        nameLabel = new JLabel(currentUser.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        info.add(nameLabel, gbc);

        gbc.gridx=0; gbc.gridy=2;
        info.add(new JLabel("Email:"), gbc);
        gbc.gridx=1;
        emailLabel = new JLabel(currentUser.getEmail());
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        info.add(emailLabel, gbc);

        gbc.gridx=0; gbc.gridy=3;
        info.add(new JLabel("Profesión:"), gbc);
        gbc.gridx=1;
        professionLabel = new JLabel(currentUser.getProfession());
        professionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        info.add(professionLabel, gbc);

        gbc.gridx=1; gbc.gridy=4; gbc.anchor=GridBagConstraints.CENTER;
        JButton edit = new JButton("✏️ Editar Perfil");
        edit.setBackground(new Color(40,80,140));
        edit.setForeground(Color.WHITE);
        edit.addActionListener(e -> editProfile());
        info.add(edit, gbc);

        add(info, BorderLayout.NORTH);
    }

    private void editProfile() {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Editar Perfil", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        JTextField nameField = new JTextField(currentUser.getName(), 20);
        JTextField profField = new JTextField(currentUser.getProfession(), 20);

        gbc.gridx=0; gbc.gridy=0; gbc.anchor=GridBagConstraints.EAST;
        dialog.add(new JLabel("Nombre:"), gbc);
        gbc.gridx=1; gbc.anchor=GridBagConstraints.WEST;
        dialog.add(nameField, gbc);

        gbc.gridx=0; gbc.gridy=1;
        dialog.add(new JLabel("Profesión:"), gbc);
        gbc.gridx=1;
        dialog.add(profField, gbc);

        gbc.gridx=1; gbc.gridy=2; gbc.anchor=GridBagConstraints.CENTER;
        JButton save = new JButton("Guardar");
        save.setBackground(new Color(40,80,140));
        save.setForeground(Color.WHITE);
        save.addActionListener(e -> {
            String newName = nameField.getText();
            String newProf = profField.getText();
            historialCambios.push(currentUser.getName());
            historialCambios.push(currentUser.getProfession());
            if (!newName.isEmpty()) { currentUser.setName(newName); nameLabel.setText(newName); }
            if (!newProf.isEmpty()) { currentUser.setProfession(newProf); professionLabel.setText(newProf); }
            JOptionPane.showMessageDialog(dialog, "✅ Perfil actualizado");
            dialog.dispose();
        });
        dialog.add(save, gbc);
        dialog.setVisible(true);
    }
}