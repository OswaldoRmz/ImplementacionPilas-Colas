/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas.colas;

/**
 *
 * @author LENOVO
 */
public class PilasColas {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        probarColaEnteros();
        probarPilaEnteros();
    }
    public static void probarColaEnteros() {
        Cola<Integer> cola = new Cola<>();

        System.out.println("=== Prueba Cola<Integer> ===");
        cola.enqueue(10);
        cola.enqueue(20);
        cola.enqueue(30);

        System.out.println(cola.toString());
        System.out.println("Frente (peek): " + cola.peek());
        System.out.println("Tamaño: " + cola.getTamanio());

        System.out.println("Atendido (dequeue): " + cola.dequeue());
        System.out.println("Atendido (dequeue): " + cola.dequeue());
        System.out.println(cola.toString());
        System.out.println("Tamaño restante: " + cola.getTamanio());
    }

    public static void probarPilaEnteros() {
        Pila<Integer> pila = new Pila<>();

        System.out.println("=== Prueba Pila<Integer> ===");
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println(pila.toString());
        System.out.println("Cima (peek): " + pila.peek());
        System.out.println("Tamaño: " + pila.getTamanio());

        System.out.println("Desapilado (pop): " + pila.pop());
        System.out.println("Desapilado (pop): " + pila.pop());
        System.out.println(pila.toString());
        System.out.println("Tamaño restante: " + pila.getTamanio());
    }
}
