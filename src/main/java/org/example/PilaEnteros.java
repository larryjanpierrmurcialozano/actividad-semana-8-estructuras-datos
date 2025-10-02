package org.example;

import java.util.ArrayDeque;

/**
 * Implementación de una pila de enteros usando ArrayDeque
 * Una pila sigue el principio LIFO (Last In, First Out)
 * El último elemento en entrar es el primero en salir
 */
public class PilaEnteros {
    // ArrayDeque es una implementación eficiente de pila y cola
    // Permite operaciones en ambos extremos con complejidad O(1)
    private ArrayDeque<Integer> pila;

    /**
     * Constructor que inicializa la pila vacía
     */
    public PilaEnteros() {
        this.pila = new ArrayDeque<>();
        System.out.println("Pila de enteros creada con ArrayDeque");
    }

    /**
     * Método para agregar un elemento al tope de la pila (push)
     * @param elemento el entero a agregar
     */
    public void apilar(int elemento) {
        pila.push(elemento); // push() agrega al frente (tope de la pila)
        System.out.println("Elemento " + elemento + " apilado. Tamaño actual: " + pila.size());
    }

    /**
     * Método para remover y obtener el elemento del tope de la pila (pop)
     * @return el elemento removido del tope
     */
    public Integer desapilar() {
        if (pila.isEmpty()) {
            System.out.println("La pila está vacía, no se puede desapilar");
            return null;
        }
        Integer elemento = pila.pop(); // pop() remueve del frente (tope de la pila)
        System.out.println("Elemento " + elemento + " desapilado. Tamaño actual: " + pila.size());
        return elemento;
    }

    /**
     * Método para ver el elemento del tope sin removerlo (peek)
     * @return el elemento del tope
     */
    public Integer verTope() {
        if (pila.isEmpty()) {
            System.out.println("La pila está vacía");
            return null;
        }
        Integer tope = pila.peek(); // peek() ve el frente sin remover
        System.out.println("Elemento en el tope: " + tope);
        return tope;
    }

    /**
     * Verifica si la pila está vacía
     * @return true si está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return pila.isEmpty();
    }

    /**
     * Obtiene el tamaño actual de la pila
     * @return número de elementos en la pila
     */
    public int tamaño() {
        return pila.size();
    }

    /**
     * Método para mostrar todos los elementos de la pila
     */
    public void mostrarPila() {
        if (pila.isEmpty()) {
            System.out.println("La pila está vacía");
        } else {
            System.out.println("Contenido de la pila (del tope hacia abajo): " + pila);
        }
    }
}
