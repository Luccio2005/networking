package model;

import java.io.Serializable;

public class User implements Serializable {
    private int id;
    private String name, email, password, profession;

    public User(int id, String name, String email, String password, String profession) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.profession = profession;
    }

    // Getters y setters
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + name + " (" + profession + ")";
    }
}