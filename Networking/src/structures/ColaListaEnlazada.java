package structures;

public class ColaListaEnlazada implements ColaTAD {

    private ListaEnlazada lista;

    public ColaListaEnlazada() {
        lista = new ListaEnlazada();
    }

    @Override
    public void enqueue(Object e) {
        lista.insertarFinal(e);
    }

    @Override
    public Object dequeue() {
        return lista.eliminarInicio();
    }

    @Override
    public Object peek() {
        return lista.obtenerPrimero();
    }

    @Override
    public boolean isEmpty() {
        return lista.isEmpty();
    }

    @Override
    public int size() {
        return lista.size;
    }

    @Override
    public void clear() {
        lista = new ListaEnlazada();
    }
}