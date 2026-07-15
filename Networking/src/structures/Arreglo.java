package structures;

public class Arreglo {
    private Object[] datos;
    private int size;

    public Arreglo(int capacidad) {
        datos = new Object[capacidad];
        size = 0;
    }

    public void insertarFinal(Object valor) {
        if (size < datos.length) {
            datos[size] = valor;
            size++;
        } else {
            // Redimensionar automáticamente
            Object[] nuevo = new Object[datos.length * 2];
            System.arraycopy(datos, 0, nuevo, 0, datos.length);
            datos = nuevo;
            datos[size++] = valor;
        }
    }

    public Object eliminarPrimero() {
        if (size == 0) throw new RuntimeException("Arreglo vacío");
        Object valor = datos[0];
        for (int i = 0; i < size - 1; i++) {
            datos[i] = datos[i + 1];
        }
        size--;
        return valor;
    }

    public Object obtenerPrimero() {
        if (size == 0) throw new RuntimeException("Arreglo vacío");
        return datos[0];
    }

    public Object obtener(int pos) {
        if (pos < 0 || pos >= size) throw new RuntimeException("Posición inválida");
        return datos[pos];
    }

    public void actualizar(Object valor, int pos) {
        if (pos >= 0 && pos < datos.length) datos[pos] = valor;
    }

    public Object eliminarUltimo(){
        if(size==0)
            throw new RuntimeException("Arreglo vacío");

        Object valor = datos[size-1];
        datos[size-1]=null;
        size--;
        return valor;
    }
    public int getSize() { return size; }
    public boolean isEmpty() { return size == 0; }

}