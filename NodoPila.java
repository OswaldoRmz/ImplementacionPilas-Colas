/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas.colas;

/**
 *
 * @author LENOVO
 */
public class NodoPila<T> {
    private T dato;          // valor almacenado en el nodo
    private NodoPila siguiente; // referencia al siguiente nodo (null si es el último)

    public NodoPila(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public NodoPila(T x, NodoPila<T> sig) {
        this.dato = x;
        this.siguiente = sig;
    }

    public void setDato(T x) {
        this.dato = x;
    }

    public T getDato() {
        return dato;
    }

    public void setSiguiente(NodoPila<T> sig) {
        this.siguiente = sig;
    }
    
    public NodoPila<T> getSiguiente() {
        return siguiente;
    }
}
