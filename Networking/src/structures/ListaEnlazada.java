package structures;

import java.io.Serializable;

public class ListaEnlazada implements Serializable {
    private Nodo cabeza;
    public int size;

    public ListaEnlazada() {
        cabeza = null;
        size = 0;
    }

    public void insertarInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        size++;
    }

    public void insertarFinal(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        size++;
    }

    public Object eliminarInicio() {
        if (cabeza == null) throw new RuntimeException("Lista vacía");
        Object dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        size--;
        return dato;
    }

    public Object obtenerPrimero() {
        if (cabeza == null) throw new RuntimeException("Lista vacía");
        return cabeza.dato;
    }

    public boolean isEmpty() { return cabeza == null; }

    public java.util.Iterator<Object> iterator() {
        return new java.util.Iterator<Object>() {
            Nodo actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public Object next() {
                Object dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
}