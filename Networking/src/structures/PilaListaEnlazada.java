package structures;

public class PilaListaEnlazada implements PilaTAD {
    private ListaEnlazada lista;

    public PilaListaEnlazada() {
        lista = new ListaEnlazada();
    }

    @Override
    public void push(Object e) {
        lista.insertarInicio(e);
    }

    @Override
    public Object pop() {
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