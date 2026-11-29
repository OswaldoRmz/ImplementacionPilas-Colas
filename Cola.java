/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas.colas;

/**
 *
 * @author LENOVO
 */
public class Cola<T> {
    private NodoCola<T> frente;  // primer elemento en salir
    private NodoCola<T> fin;     // último elemento en llegar
    private int tamanio;         // cantidad de elementos almacenados

    // Inicializa una cola vacia
    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    // Verifica si la cola está vacia
    public boolean estaVacia() {
        if (frente == null) {
            return true;
        } else {
            return false;
        }
    }

    // Obtiene la cantidad de elementos en la cola
    public int getTamanio() {
        return tamanio;
    }

    // Inserta un elemento al final de la cola
    public void enqueue(T x) {
        NodoCola<T> nuevo = new NodoCola<>(x);
        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.setSiguiente(nuevo);
        }
        fin = nuevo;
        tamanio++;
    }

    // Elimina y devuelve el elemento ubicado al frente de la cola
    public T dequeue() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede hacer dequeue con la cola vacia");
        }
        T datoEliminado = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return datoEliminado;
    }

    // Devuelve el elemento al frente de la cola sin eliminarlo
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede consultar el frente con la cola vacia");
        }
        return frente.getDato();
    }

    @Override
    public String toString() {
        String res = "Frente -> ";
        NodoCola<T> aux = frente;
        while (aux != null) {
            res = res + "[" + aux.getDato() + "]-->";
            aux = aux.getSiguiente();
        }
        res = res + "null";
        return res;
    }
}
