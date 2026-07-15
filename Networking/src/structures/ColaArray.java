package structures;

public class ColaArray implements ColaTAD {
    private Arreglo datos;

    public ColaArray(int capacidad) {
        datos = new Arreglo(capacidad);
    }

    @Override
    public void enqueue(Object e) {
        datos.insertarFinal(e);
    }

    @Override
    public Object dequeue() {
        return datos.eliminarPrimero();
    }

    @Override
    public Object peek() {
        return datos.obtenerPrimero();
    }

    @Override
    public boolean isEmpty() {
        return datos.isEmpty();
    }

    @Override
    public int size() {
        return datos.getSize();
    }

    @Override
    public void clear() {
        datos = new Arreglo(10);
    }
}
