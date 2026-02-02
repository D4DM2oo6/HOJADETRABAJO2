public interface Pila<T> {
    void apilar(T item);
    T desapilar();
    T verTope();
    boolean estaVacia();
    int tamano();
    void limpiar();
}