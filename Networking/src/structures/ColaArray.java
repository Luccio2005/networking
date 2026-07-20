package structures;

public class ColaArray implements ColaTAD {
    private Arreglo datos;
    private int capacidadMax;

    public ColaArray(int capacidad) {
        datos = new Arreglo(capacidad);
        capacidadMax = capacidad;
    }

    @Override
    public void enqueue(Object e) {

        if (datos.getSize() >= capacidadMax) {
            datos.eliminarPrimero();
        }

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
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < datos.getSize(); i++) {
            sb.append(i + 1)
                    .append(". ")
                    .append(datos.obtener(i))
                    .append("\n");
        }

        return sb.toString();
    }

}
