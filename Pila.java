/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas.colas;

/**
 *
 * @author LENOVO
 */
public class Pila<T> {
    private NodoPila<T> tope;  // elemento en la cima de la pila
    private int tamanio;   // cantidad de elementos almacenados

    public Pila() {
        this.tope = null;
        this.tamanio = 0;
    }

    // Verifica si la pila está vacia
    public boolean estaVacia() {
        if (tope == null) {
            return true;
        } else {
            return false;
        }
    }

    // Obtiene la cantidad de elementos en la pila
    public int getTamanio() {
        return tamanio;
    }

    // Inserta un elemento en la cima de la pila
    public void push(T x) {
        NodoPila<T> nuevo = new NodoPila<>(x, tope);
        tope = nuevo;
        tamanio++;
    }

    // Elimina y devuelve el elemento en la cima de la pila
    public T pop() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede hacer pop con la pila vacia");
        }
        T datoEliminado = tope.getDato();
        tope = tope.getSiguiente();
        tamanio--;
        return datoEliminado;
    }

    // Devuelve el elemento en la cima de la pila sin eliminarlo
    public T peek() {
        if (estaVacia()) {
            throw new IllegalStateException("No se puede consultar la cima con la pila vacia");
        }
        return tope.getDato();
    }

    // Representa la pila desde el tope hasta la base
    @Override
    public String toString() {
        String res = "Tope -> ";
        NodoPila<T> aux = tope;
        while (aux != null) {
            res = res + "[" + aux.getDato() + "]-->";
            aux = aux.getSiguiente();
        }
        res = res + "null";
        return res;
    }
}
