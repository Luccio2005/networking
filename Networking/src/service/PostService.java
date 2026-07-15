package service;

import model.Post;
import model.Timeline;
import structures.ListaDobleEnlazada;
import structures.ListaEnlazada;

import java.io.Serializable;

public class PostService implements Serializable {
    private ListaEnlazada posts = new ListaEnlazada();
    private ListaEnlazada timelines = new ListaEnlazada();
    private Trie trie = new Trie();   // <- ahora usa structures.Trie
    private int nextId = 1;

    private transient UserService userService;

    public void setUserService(UserService userService) { this.userService = userService; }

    private Timeline getTimelineInterno(int userId) {

        java.util.Iterator<Object> it = timelines.iterator();

        while (it.hasNext()) {

            Timeline t = (Timeline) it.next();

            if (t.getUserId() == userId) {
                return t;
            }

        }

        Timeline nueva = new Timeline(userId);

        timelines.insertarFinal(nueva);

        return nueva;

    }
    private Post buscarPost(int id) {

        java.util.Iterator<Object> it = posts.iterator();

        while (it.hasNext()) {

            Post p = (Post) it.next();

            if (p.getId() == id) {
                return p;
            }

        }

        return null;

    }

    public Post createPost(int authorId, String text) {
        if (userService.findById(authorId) == null) {
            System.out.println("❌ Autor no existe.");
            return null;
        }
        Post post = new Post(nextId++, authorId, text);
        posts.insertarFinal(post);

        getTimelineInterno(authorId).getPublicaciones().insertarInicio(post);

        String[] words = text.toLowerCase().split("\\s+");
        for (String w : words) {
            trie.insertar(w, post.getId());   // <- método insertar
        }

        System.out.println("✅ Publicación creada.");
        return post;
    }

    public ListaDobleEnlazada getTimeline(int userId) {

        return getTimelineInterno(userId).getPublicaciones();

    }

    public ListaEnlazada searchByKeyword(String keyword) {
        ListaEnlazada ids = trie.buscar(keyword);   // <- método buscar
        ListaEnlazada result = new ListaEnlazada();
        java.util.Iterator<Object> it = ids.iterator();
        while (it.hasNext()) {
            int id = (int) it.next();
            Post p = buscarPost(id);
            if (p != null) result.insertarFinal(p);
        }
        return result;
    }

    public void likePost(int postId, int userId) {
        Post p = buscarPost(postId);
        if (p == null) {
            System.out.println("❌ Publicación no existe.");
            return;
        }
        p.addLike();
        System.out.println("👍 Like agregado.");
    }

    public Post getPost(int id) {
        return buscarPost(id);
    }
}