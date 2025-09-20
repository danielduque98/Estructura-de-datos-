/**
 * Pila manual (Stack) implementada con nodos enlazados.
 * Operaciones: push, pop, peek, isEmpty.
 * Autor: <jorge daniel londono duque > - <estructura de datos>
 */

public class MiPila<T> {
    private static class Nodo<E> {
        E dato;
        Nodo<E> siguiente;
        Nodo(E dato, Nodo<E> sig) { this.dato = dato; this.siguiente = sig; }
    }
    private Nodo<T> cima;
    private int tamanio = 0;

    public void push(T valor) { cima = new Nodo<>(valor, cima); tamanio++; }

    public T pop() {
        if (isEmpty()) throw new IllegalStateException("Pila vacía");
        T v = cima.dato; cima = cima.siguiente; tamanio--; return v;
    }

    public T peek() {
        if (isEmpty()) throw new IllegalStateException("Pila vacía");
        return cima.dato;
    }

    public boolean isEmpty() { return cima == null; }
    public int size() { return tamanio; }
    public void clear() { cima = null; tamanio = 0; }
}

