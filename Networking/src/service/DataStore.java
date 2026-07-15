package service;

import java.io.*;

public class DataStore {
    private static final String FILE = "datos.ser";

    public static void save(UserService us, ConnectionService cs, PostService ps, NotificationService ns) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(us);
            oos.writeObject(cs);
            oos.writeObject(ps);
            oos.writeObject(ns);
            System.out.println("💾 Datos guardados.");
        } catch (IOException e) {
            System.err.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public static Object[] load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            UserService us = (UserService) ois.readObject();
            ConnectionService cs = (ConnectionService) ois.readObject();
            PostService ps = (PostService) ois.readObject();
            NotificationService ns = (NotificationService) ois.readObject();
            System.out.println("📂 Datos cargados.");
            return new Object[]{us, cs, ps, ns};
        } catch (FileNotFoundException e) {
            System.out.println("ℹ️ No hay datos previos.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ Error al cargar: " + e.getMessage());
        }
        return null;
    }
}
