package org.example;

import java.util.LinkedList;

/**
 * Implementación de una cola de cadenas usando LinkedList
 * Una cola sigue el principio FIFO (First In, First Out)
 * El primer elemento en entrar es el primero en salir
 */
public class ColaCadenas {
    // LinkedList es una implementación doblemente enlazada
    // Permite inserción y eliminación eficiente en ambos extremos
    private LinkedList<String> cola;

    /**
     * Constructor que inicializa la cola vacía
     */
    public ColaCadenas() {
        this.cola = new LinkedList<>();
        System.out.println("Cola de cadenas creada con LinkedList");
    }

    /**
     * Método para agregar un elemento al final de la cola (enqueue)
     * @param elemento la cadena a agregar
     */
    public void encolar(String elemento) {
        cola.offer(elemento); // offer() agrega al final de la cola
        System.out.println("Cadena '" + elemento + "' encolada. Tamaño actual: " + cola.size());
    }

    /**
     * Método para remover y obtener el primer elemento de la cola (dequeue)
     * @return el elemento removido del frente
     */
    public String desencolar() {
        if (cola.isEmpty()) {
            System.out.println("La cola está vacía, no se puede desencolar");
            return null;
        }
        String elemento = cola.poll(); // poll() remueve del frente de la cola
        System.out.println("Cadena '" + elemento + "' desencolada. Tamaño actual: " + cola.size());
        return elemento;
    }

    /**
     * Método para ver el primer elemento sin removerlo (peek)
     * @return el primer elemento de la cola
     */
    public String verFrente() {
        if (cola.isEmpty()) {
            System.out.println("La cola está vacía");
            return null;
        }
        String frente = cola.peek(); // peek() ve el frente sin remover
        System.out.println("Elemento al frente: '" + frente + "'");
        return frente;
    }

    /**
     * Verifica si la cola está vacía
     * @return true si está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return cola.isEmpty();
    }

    /**
     * Obtiene el tamaño actual de la cola
     * @return número de elementos en la cola
     */
    public int tamaño() {
        return cola.size();
    }

    /**
     * Método para mostrar todos los elementos de la cola
     */
    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("La cola está vacía");
        } else {
            System.out.println("Contenido de la cola (del frente al final): " + cola);
        }
    }
}
