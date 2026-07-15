package gui;

import model.*;
import service.*;
import structures.ListaDobleEnlazada;
import structures.ListaEnlazada;
import javax.swing.*;
import java.awt.*;
import structures.PilaListaEnlazada;

public class PostsPanel extends JPanel {
    private User currentUser;
    private UserService userService;
    private PostService postService;
    private NotificationService notificationService;
    private JTextArea timelineArea, searchResultsArea;
    private JTextField postField, searchField;
    private PilaListaEnlazada historial = new PilaListaEnlazada();

    public PostsPanel(User user, UserService us, PostService ps, NotificationService ns) {
        this.currentUser = user;
        this.userService = us;
        this.postService = ps;
        this.notificationService = ns;
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        initComponents();
        refreshTimeline();
    }

    private void initComponents() {
        JPanel top = new JPanel(new BorderLayout(10,10));
        top.setBorder(BorderFactory.createTitledBorder("📝 Nueva Publicación"));
        postField = new JTextField();
        top.add(postField, BorderLayout.CENTER);
        JButton postBtn = new JButton("📤 Publicar");
        postBtn.setBackground(new Color(40,80,140));
        postBtn.setForeground(Color.WHITE);
        postBtn.addActionListener(e -> createPost());
        top.add(postBtn, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setDividerLocation(450);

        timelineArea = new JTextArea();
        timelineArea.setEditable(false);
        timelineArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane timelineSc = new JScrollPane(timelineArea);
        timelineSc.setBorder(BorderFactory.createTitledBorder("📰 Mi Timeline"));
        split.setLeftComponent(timelineSc);

        JPanel right = new JPanel(new BorderLayout(10,10));
        right.setBorder(BorderFactory.createTitledBorder("🔍 Buscar & Likes"));

        JPanel searchP = new JPanel(new BorderLayout(5,5));
        searchField = new JTextField();
        searchP.add(searchField, BorderLayout.CENTER);
        JButton searchBtn = new JButton("🔍 Buscar");
        searchBtn.addActionListener(e -> searchPosts());
        searchP.add(searchBtn, BorderLayout.EAST);
        right.add(searchP, BorderLayout.NORTH);

        searchResultsArea = new JTextArea();
        searchResultsArea.setEditable(false);
        searchResultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane searchSc = new JScrollPane(searchResultsArea);
        right.add(searchSc, BorderLayout.CENTER);

        JPanel likeP = new JPanel(new FlowLayout(FlowLayout.LEFT));
        likeP.add(new JLabel("ID Post:"));
        JTextField likeField = new JTextField(8);
        likeP.add(likeField);
        JButton likeBtn = new JButton("❤️ Like");
        likeBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(likeField.getText());
                likePost(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        likeP.add(likeBtn);
        right.add(likeP, BorderLayout.SOUTH);

        split.setRightComponent(right);
        add(split, BorderLayout.CENTER);
    }

    private void createPost() {
        String text = postField.getText();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe algo", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Post p = postService.createPost(currentUser.getId(), text);
        if (p != null) {
            postField.setText("");
            refreshTimeline();
            JOptionPane.showMessageDialog(this, "✅ Publicación creada (ID: " + p.getId() + ")", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void refreshTimeline() {
        StringBuilder sb = new StringBuilder();
        ListaDobleEnlazada posts = postService.getTimeline(currentUser.getId());
        if (posts.isEmpty()) sb.append("No hay publicaciones.\n");
        else {
            java.util.Iterator<Object> it = posts.iterator();
            while (it.hasNext()) {
                Post p = (Post) it.next();
                historial.push(p);
                User author = userService.findById(p.getAuthorId());
                sb.append("📌 ID: ").append(p.getId())
                        .append(" | Autor: ").append(author != null ? author.getName() : "?")
                        .append("\n  ").append(p.getText())
                        .append("\n  ❤️ ").append(p.getLikes()).append(" likes | ")
                        .append(p.getTimestamp()).append("\n\n");
            }
        }
        timelineArea.setText(sb.toString());
    }

    private void searchPosts() {
        String word = searchField.getText();
        if (word.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa una palabra", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        ListaEnlazada results = postService.searchByKeyword(word);
        if (results.isEmpty()) sb.append("No se encontraron publicaciones.\n");
        else {
            java.util.Iterator<Object> it = results.iterator();
            while (it.hasNext()) {
                Post p = (Post) it.next();
                User author = userService.findById(p.getAuthorId());
                sb.append("📌 ID: ").append(p.getId())
                        .append(" | Autor: ").append(author != null ? author.getName() : "?")
                        .append("\n  ").append(p.getText())
                        .append("\n  ❤️ ").append(p.getLikes()).append(" likes\n\n");
            }
        }
        searchResultsArea.setText(sb.toString());
    }

    private void likePost(int postId) {
        postService.likePost(postId, currentUser.getId());
        Post p = postService.getPost(postId);
        if (p != null) {
            notificationService.notifyUser(p.getAuthorId(),
                    currentUser.getName() + " le dio like a tu publicación", "LIKE");
            JOptionPane.showMessageDialog(this, "❤️ Like agregado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            refreshTimeline();
        }
    }
}
