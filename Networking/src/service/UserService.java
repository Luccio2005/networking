package service;

import model.User;
import structures.ListaEnlazada;

import java.io.Serializable;

public class UserService implements Serializable {

    private ListaEnlazada usuarios;
    private int nextId = 1;

    public UserService() {
        usuarios = new ListaEnlazada();
    }

    public User register(String name, String email, String password, String profession) {

        // Verificar si el email ya existe
        java.util.Iterator<Object> it = usuarios.iterator();

        while (it.hasNext()) {
            User u = (User) it.next();

            if (u.getEmail().equalsIgnoreCase(email)) {
                System.out.println("❌ Email ya registrado.");
                return null;
            }
        }

        User user = new User(nextId++, name, email, password, profession);
        usuarios.insertarFinal(user);

        System.out.println("✅ Usuario registrado con ID: " + user.getId());

        return user;
    }

    public User login(String email, String password) {

        java.util.Iterator<Object> it = usuarios.iterator();

        while (it.hasNext()) {

            User u = (User) it.next();

            if (u.getEmail().equalsIgnoreCase(email)
                    && u.getPassword().equals(password)) {

                System.out.println("✅ Login exitoso.");
                return u;
            }
        }

        System.out.println("❌ Credenciales incorrectas.");

        return null;
    }

    public User findById(int id) {

        java.util.Iterator<Object> it = usuarios.iterator();

        while (it.hasNext()) {

            User u = (User) it.next();

            if (u.getId() == id) {
                return u;
            }
        }

        return null;
    }

    public ListaEnlazada searchByName(String namePart) {

        ListaEnlazada resultado = new ListaEnlazada();

        java.util.Iterator<Object> it = usuarios.iterator();

        while (it.hasNext()) {

            User u = (User) it.next();

            if (u.getName().toLowerCase().contains(namePart.toLowerCase())) {
                resultado.insertarFinal(u);
            }
        }

        return resultado;
    }

}