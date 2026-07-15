package model;

import java.io.Serializable;
import java.util.Date;

public class Post implements Serializable {
    private int id, authorId, likes;
    private String text;
    private Date timestamp;

    public Post(int id, int authorId, String text) {
        this.id = id;
        this.authorId = authorId;
        this.text = text;
        this.likes = 0;
        this.timestamp = new Date();
    }

    // Getters y setters
    public int getId() { return id; }
    public int getAuthorId() { return authorId; }
    public String getText() { return text; }
    public int getLikes() { return likes; }
    public void addLike() { likes++; }
    public Date getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "Post " + id + " | Autor: " + authorId + " | " + text + " | Likes: " + likes;
    }
}