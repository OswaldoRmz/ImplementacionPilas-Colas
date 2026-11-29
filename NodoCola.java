/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas.colas;

/**
 *
 * @author LENOVO
 */
public class NodoCola<T> {
    private T dato;              // valor almacenado en el nodo
    private NodoCola<T> siguiente; // referencia al siguiente nodo (null si es el último)
    
    public NodoCola(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public NodoCola(T x, NodoCola<T> sig) {
        this.dato = x;
        this.siguiente = sig;
    }

    public void setDato(T x) {
        this.dato = x;
    }

    public T getDato() {
        return dato;
    }

    public void setSiguiente(NodoCola<T> sig) {
        this.siguiente = sig;
    }

    public NodoCola<T> getSiguiente() {
        return siguiente;
    }
}
