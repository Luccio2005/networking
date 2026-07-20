package structures;

public class ListaDobleEnlazada {
    private static class NodoDoble {
        Object dato;
        NodoDoble anterior, siguiente;
        NodoDoble(Object dato) { this.dato = dato; }
    }

    private NodoDoble cabeza, cola;
    public int size;

    public void insertarInicio(Object dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (cabeza == null) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        size++;
    }

    public void insertarFinal(Object dato) {
        NodoDoble nuevo = new NodoDoble(dato);
        if (cola == null) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        size++;
    }

    public Object eliminarInicio() {
        if (cabeza == null) throw new RuntimeException("Lista vacía");
        Object dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        if (cabeza != null) cabeza.anterior = null;
        else cola = null;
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
            NodoDoble actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public Object next() {
                Object dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
    public java.util.Iterator<Object> reverseIterator() {
        return new java.util.Iterator<Object>() {
            NodoDoble actual = cola;

            public boolean hasNext() {
                return actual != null;
            }

            public Object next() {
                Object dato = actual.dato;
                actual = actual.anterior;
                return dato;
            }
        };
    }
}