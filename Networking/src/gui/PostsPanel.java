package gui;

import java.awt.*;
import javax.swing.*;

import model.Post;
import model.User;
import service.NotificationService;
import service.PostService;
import service.UserService;
import structures.ListaDobleEnlazada;
import structures.ListaEnlazada;
import structures.PilaListaEnlazada;

public class PostsPanel extends JPanel {

    private User currentUser;
    private UserService userService;
    private PostService postService;
    private NotificationService notificationService;

    private JTextArea timelineArea;
    private JTextArea searchResultsArea;
    private JTextArea historyArea;

    private JTextField postField;
    private JTextField searchField;

    // Pila para las palabras buscadas
    private PilaListaEnlazada historial = new PilaListaEnlazada();

    // false: publicaciones recientes primero
    // true: publicaciones antiguas primero
    private boolean ordenInverso = false;

    public PostsPanel(
            User user,
            UserService us,
            PostService ps,
            NotificationService ns
    ) {
        this.currentUser = user;
        this.userService = us;
        this.postService = ps;
        this.notificationService = ns;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        initComponents();
        refreshTimeline();
    }

    private void initComponents() {

        // ==============================
        // NUEVA PUBLICACIÓN
        // ==============================

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBorder(
                BorderFactory.createTitledBorder("📝 Nueva Publicación")
        );

        postField = new JTextField();
        top.add(postField, BorderLayout.CENTER);

        JButton postBtn = new JButton("📤 Publicar");
        postBtn.setBackground(new Color(40, 80, 140));
        postBtn.setForeground(Color.WHITE);
        postBtn.addActionListener(e -> createPost());

        top.add(postBtn, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // División principal
        JSplitPane split = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT
        );

        split.setDividerLocation(450);

        // ==============================
        // PARTE IZQUIERDA: TIMELINE
        // ==============================

        JPanel timelinePanel = new JPanel(
                new BorderLayout(5, 5)
        );

        JPanel timelineTop = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton orderBtn = new JButton("↕ Cambiar orden");

        orderBtn.addActionListener(e -> {
            ordenInverso = !ordenInverso;
            refreshTimeline();
        });

        timelineTop.add(orderBtn);
        timelinePanel.add(timelineTop, BorderLayout.NORTH);

        timelineArea = new JTextArea();
        timelineArea.setEditable(false);
        timelineArea.setFont(
                new Font("Monospaced", Font.PLAIN, 12)
        );

        JScrollPane timelineSc =
                new JScrollPane(timelineArea);

        timelineSc.setBorder(
                BorderFactory.createTitledBorder("📰 Mi Timeline")
        );

        timelinePanel.add(timelineSc, BorderLayout.CENTER);
        split.setLeftComponent(timelinePanel);

        // ==============================
        // PARTE DERECHA: BÚSQUEDA
        // ==============================

        JPanel right = new JPanel(
                new BorderLayout(10, 10)
        );

        right.setBorder(
                BorderFactory.createTitledBorder(
                        "🔍 Buscar publicaciones"
                )
        );

        // Campo de búsqueda
        JPanel searchP = new JPanel(
                new BorderLayout(5, 5)
        );

        searchField = new JTextField();
        searchP.add(searchField, BorderLayout.CENTER);

        JButton searchBtn = new JButton("🔍 Buscar");
        searchBtn.addActionListener(e -> searchPosts());

        searchP.add(searchBtn, BorderLayout.EAST);
        right.add(searchP, BorderLayout.NORTH);

        // Resultados + historial
        JPanel searchCenter = new JPanel(
                new GridLayout(2, 1, 10, 10)
        );

        searchResultsArea = new JTextArea();
        searchResultsArea.setEditable(false);
        searchResultsArea.setFont(
                new Font("Monospaced", Font.PLAIN, 12)
        );

        JScrollPane searchSc =
                new JScrollPane(searchResultsArea);

        searchSc.setBorder(
                BorderFactory.createTitledBorder(
                        "📄 Resultado actual"
                )
        );

        searchCenter.add(searchSc);

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(
                new Font("Monospaced", Font.PLAIN, 12)
        );

        JScrollPane historySc =
                new JScrollPane(historyArea);

        historySc.setBorder(
                BorderFactory.createTitledBorder(
                        "🕘 Historial de búsquedas — Pila"
                )
        );

        searchCenter.add(historySc);
        right.add(searchCenter, BorderLayout.CENTER);

        // Área de likes
        JPanel likeP = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        likeP.add(new JLabel("ID Post:"));

        JTextField likeField = new JTextField(8);
        likeP.add(likeField);

        JButton likeBtn = new JButton("Like");

        likeBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(
                        likeField.getText()
                );

                likePost(id);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "ID inválido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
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
            JOptionPane.showMessageDialog(
                    this,
                    "Escribe algo :)",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        Post p = postService.createPost(
                currentUser.getId(),
                text
        );

        if (p != null) {
            postField.setText("");
            refreshTimeline();

            JOptionPane.showMessageDialog(
                    this,
                    "Publicación creada (ID: "
                            + p.getId() + ")",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void refreshTimeline() {

        StringBuilder sb = new StringBuilder();

        ListaDobleEnlazada posts =
                postService.getTimeline(
                        currentUser.getId()
                );

        if (posts.isEmpty()) {
            sb.append("No hay publicaciones.\n");
        } else {

            java.util.Iterator<Object> it;

            if (ordenInverso) {
                // Cola hacia cabeza:
                // publicaciones antiguas primero
                it = posts.reverseIterator();
            } else {
                // Cabeza hacia cola:
                // publicaciones recientes primero
                it = posts.iterator();
            }

            while (it.hasNext()) {

                Post p = (Post) it.next();

                User author = userService.findById(
                        p.getAuthorId()
                );

                sb.append("📌 ID: ")
                        .append(p.getId())
                        .append(" | Autor: ")
                        .append(
                                author != null
                                        ? author.getName()
                                        : "?"
                        )
                        .append("\n  ")
                        .append(p.getText())
                        .append("\n  ")
                        .append(p.getLikes())
                        .append(" likes | ")
                        .append(p.getTimestamp())
                        .append("\n\n");
            }
        }

        timelineArea.setText(sb.toString());
    }

    private void searchPosts() {

        String word = searchField.getText().trim();

        if (word.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Ingresa una palabra",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // Guarda la palabra en la pila
        historial.push(word);

        // Muestra la pila
        actualizarHistorial();

        StringBuilder sb = new StringBuilder();

        ListaEnlazada results =
                postService.searchByKeyword(word);

        if (results.isEmpty()) {
            sb.append(
                    "No se encontraron publicaciones.\n"
            );
        } else {

            java.util.Iterator<Object> it =
                    results.iterator();

            while (it.hasNext()) {

                Post p = (Post) it.next();

                User author = userService.findById(
                        p.getAuthorId()
                );

                sb.append("📌 ID: ")
                        .append(p.getId())
                        .append(" | Autor: ")
                        .append(
                                author != null
                                        ? author.getName()
                                        : "?"
                        )
                        .append("\n  ")
                        .append(p.getText())
                        .append("\n  ")
                        .append(p.getLikes())
                        .append(" likes\n\n");
            }
        }

        searchResultsArea.setText(sb.toString());
    }

    private void actualizarHistorial() {

        StringBuilder sb = new StringBuilder();

        /*
         * Pila auxiliar para recuperar los elementos
         * sin destruir la pila original.
         */
        PilaListaEnlazada auxiliar =
                new PilaListaEnlazada();

        int posicion = 1;

        // Sale primero la última búsqueda: LIFO
        while (!historial.isEmpty()) {

            Object busqueda = historial.pop();

            sb.append(posicion++)
                    .append(". ")
                    .append(busqueda)
                    .append("\n");

            auxiliar.push(busqueda);
        }

        /*
         * Restauramos los elementos en la pila
         * principal.
         */
        while (!auxiliar.isEmpty()) {
            historial.push(auxiliar.pop());
        }

        historyArea.setText(sb.toString());
    }

    private void likePost(int postId) {

        postService.likePost(
                postId,
                currentUser.getId()
        );

        Post p = postService.getPost(postId);

        if (p != null) {

            notificationService.notifyUser(
                    p.getAuthorId(),
                    currentUser.getName()
                            + " le dio like a tu publicación",
                    "LIKE"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Like agregado",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
            );

            refreshTimeline();
        }
    }
}
