package org.example;

/**
 * Implementación de una cola circular de enteros usando un arreglo fijo
 * Una cola circular reutiliza las posiciones del arreglo cuando se liberan
 * Es más eficiente en memoria ya que tiene tamaño fijo
 */
public class ColaCircularEnteros {
    // Arreglo fijo para almacenar los elementos
    private int[] arreglo;

    // Índice del primer elemento (frente de la cola)
    private int frente;

    // Índice donde se insertará el próximo elemento
    private int trasera;

    // Número actual de elementos en la cola
    private int tamaño;

    // Capacidad máxima de la cola
    private int capacidad;

    /**
     * Constructor que inicializa la cola circular con una capacidad específica
     * @param capacidad tamaño máximo de la cola
     */
    public ColaCircularEnteros(int capacidad) {
        this.capacidad = capacidad;
        this.arreglo = new int[capacidad];
        this.frente = 0;
        this.trasera = 0;
        this.tamaño = 0;
        System.out.println("Cola circular de enteros creada con capacidad: " + capacidad);
    }

    /**
     * Método para agregar un elemento a la cola circular (enqueue)
     * @param elemento el entero a agregar
     * @return true si se pudo agregar, false si la cola está llena
     */
    public boolean encolar(int elemento) {
        if (estaLlena()) {
            System.out.println("La cola está llena, no se puede encolar el elemento " + elemento);
            return false;
        }

        // Agregar el elemento en la posición trasera
        arreglo[trasera] = elemento;

        // Mover la trasera de forma circular: si llega al final, vuelve al inicio
        trasera = (trasera + 1) % capacidad;

        // Incrementar el tamaño
        tamaño++;

        System.out.println("Elemento " + elemento + " encolado. Tamaño actual: " + tamaño);
        return true;
    }

    /**
     * Método para remover y obtener el primer elemento de la cola (dequeue)
     * @return el elemento removido, o null si la cola está vacía
     */
    public Integer desencolar() {
        if (estaVacia()) {
            System.out.println("La cola está vacía, no se puede desencolar");
            return null;
        }

        // Obtener el elemento del frente
        int elemento = arreglo[frente];

        // Mover el frente de forma circular: si llega al final, vuelve al inicio
        frente = (frente + 1) % capacidad;

        // Decrementar el tamaño
        tamaño--;

        System.out.println("Elemento " + elemento + " desencolado. Tamaño actual: " + tamaño);
        return elemento;
    }

    /**
     * Método para ver el primer elemento sin removerlo (peek)
     * @return el primer elemento de la cola
     */
    public Integer verFrente() {
        if (estaVacia()) {
            System.out.println("La cola está vacía");
            return null;
        }
        int elemento = arreglo[frente];
        System.out.println("Elemento al frente: " + elemento);
        return elemento;
    }

    /**
     * Verifica si la cola está vacía
     * @return true si está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return tamaño == 0;
    }

    /**
     * Verifica si la cola está llena
     * @return true si está llena, false en caso contrario
     */
    public boolean estaLlena() {
        return tamaño == capacidad;
    }

    /**
     * Obtiene el tamaño actual de la cola
     * @return número de elementos en la cola
     */
    public int tamaño() {
        return tamaño;
    }

    /**
     * Obtiene la capacidad máxima de la cola
     * @return capacidad máxima
     */
    public int capacidad() {
        return capacidad;
    }

    /**
     * Método para mostrar todos los elementos de la cola circular
     */
    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("La cola circular está vacía");
            return;
        }

        System.out.print("Contenido de la cola circular: [");

        // Recorrer la cola de forma circular desde el frente
        for (int i = 0; i < tamaño; i++) {
            int indice = (frente + i) % capacidad;
            System.out.print(arreglo[indice]);
            if (i < tamaño - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
        System.out.println("Frente en índice: " + frente + ", Trasera en índice: " + trasera);
    }
}
