package structures;

public class PilaArray implements PilaTAD {
    private Arreglo datos;

    public PilaArray(int capacidad) {
        datos = new Arreglo(capacidad);
    }

    @Override
    public void push(Object e) {
        datos.insertarFinal(e);  // insertamos al final
    }

    @Override
    public Object pop() {
        if (isEmpty())
            throw new RuntimeException("Pila vacía");

        return datos.eliminarUltimo();
    }

    @Override
    public Object peek() {
        if (isEmpty()) throw new RuntimeException("Pila vacía");
        return datos.obtener(datos.getSize() - 1);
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