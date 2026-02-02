import java.util.Arrays;

public class PilaArregloDinamico<T> implements Pila<T> {

    private Object[] elementos;
    private int cantidad;
    private int capacidad;

    public PilaArregloDinamico(int capacidadInicial) {
        if (capacidadInicial < 1) {
            capacidadInicial = 1;
        }
        this.capacidad = capacidadInicial;
        this.elementos = new Object[this.capacidad];
        this.cantidad = 0;
    }

    @Override
    public void apilar(T item) {
        asegurarCapacidad(cantidad + 1);
        elementos[cantidad] = item;
        cantidad++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        cantidad--;
        T valor = (T) elementos[cantidad];
        elementos[cantidad] = null;
        return valor;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T verTope() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía.");
        }
        return (T) elementos[cantidad - 1];
    }

    @Override
    public boolean estaVacia() {
        return cantidad == 0;
    }

    @Override
    public int tamano() {
        return cantidad;
    }

    @Override
    public void limpiar() {
        Arrays.fill(elementos, 0, cantidad, null);
        cantidad = 0;
    }

    private void asegurarCapacidad(int minCapacidad) {
        if (minCapacidad <= capacidad) return;

        int nuevaCapacidad = capacidad;
        while (nuevaCapacidad < minCapacidad) {
            nuevaCapacidad *= 2;
        }

        elementos = Arrays.copyOf(elementos, nuevaCapacidad);
        capacidad = nuevaCapacidad;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < cantidad; i++) {
            sb.append(elementos[i]);
            if (i < cantidad - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}