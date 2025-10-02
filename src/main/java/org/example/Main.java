package org.example;

/**
 * Clase principal para demostrar el funcionamiento de:
 * 1. Pila de enteros con ArrayDeque
 * 2. Cola de cadenas con LinkedList
 * 3. Cola circular de enteros con arreglo fijo
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DE ESTRUCTURAS DE DATOS ===\n");

        // Demostrar la pila de enteros con ArrayDeque
        demostrarPilaEnteros();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demostrar la cola de cadenas con LinkedList
        demostrarColaCadenas();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demostrar la cola circular de enteros con arreglo fijo
        demostrarColaCircular();
    }

    /**
     * Método para demostrar el funcionamiento de la pila de enteros
     */
    private static void demostrarPilaEnteros() {
        System.out.println("🔴 DEMOSTRACIÓN: PILA DE ENTEROS CON ARRAYDEQUE");
        System.out.println("La pila sigue el principio LIFO (Last In, First Out)\n");

        // Crear una nueva pila
        PilaEnteros pila = new PilaEnteros();

        // Apilar varios elementos
        System.out.println("Apilando elementos:");
        pila.apilar(10);
        pila.apilar(20);
        pila.apilar(30);
        pila.apilar(40);

        // Mostrar el contenido actual
        pila.mostrarPila();

        // Ver el tope sin remover
        pila.verTope();

        // Desapilar algunos elementos
        System.out.println("\nDesapilando elementos:");
        pila.desapilar();
        pila.desapilar();

        // Mostrar el estado actual
        pila.mostrarPila();

        // Verificar si está vacía
        System.out.println("¿La pila está vacía? " + pila.estaVacia());
        System.out.println("Tamaño actual: " + pila.tamaño());
    }

    /**
     * Método para demostrar el funcionamiento de la cola de cadenas
     */
    private static void demostrarColaCadenas() {
        System.out.println("🟡 DEMOSTRACIÓN: COLA DE CADENAS CON LINKEDLIST");
        System.out.println("La cola sigue el principio FIFO (First In, First Out)\n");

        // Crear una nueva cola
        ColaCadenas cola = new ColaCadenas();

        // Encolar varios elementos
        System.out.println("Encolando elementos:");
        cola.encolar("Primero");
        cola.encolar("Segundo");
        cola.encolar("Tercero");
        cola.encolar("Cuarto");

        // Mostrar el contenido actual
        cola.mostrarCola();

        // Ver el frente sin remover
        cola.verFrente();

        // Desencolar algunos elementos
        System.out.println("\nDesencolando elementos:");
        cola.desencolar();
        cola.desencolar();

        // Mostrar el estado actual
        cola.mostrarCola();

        // Verificar si está vacía
        System.out.println("¿La cola está vacía? " + cola.estaVacia());
        System.out.println("Tamaño actual: " + cola.tamaño());
    }

    /**
     * Método para demostrar el funcionamiento de la cola circular
     */
    private static void demostrarColaCircular() {
        System.out.println("🟢 DEMOSTRACIÓN: COLA CIRCULAR DE ENTEROS CON ARREGLO FIJO");
        System.out.println("La cola circular reutiliza las posiciones del arreglo\n");

        // Crear una cola circular con capacidad de 5 elementos
        ColaCircularEnteros colaCircular = new ColaCircularEnteros(5);

        // Encolar elementos hasta llenar la cola
        System.out.println("Encolando elementos hasta llenar la cola:");
        colaCircular.encolar(100);
        colaCircular.encolar(200);
        colaCircular.encolar(300);
        colaCircular.encolar(400);
        colaCircular.encolar(500);

        // Mostrar la cola llena
        colaCircular.mostrarCola();

        // Intentar agregar un elemento más (debería fallar)
        System.out.println("\nIntentando agregar elemento a cola llena:");
        colaCircular.encolar(600);

        // Ver el frente
        colaCircular.verFrente();

        // Desencolar algunos elementos
        System.out.println("\nDesencolando elementos:");
        colaCircular.desencolar();
        colaCircular.desencolar();

        // Mostrar el estado después de desencolar
        colaCircular.mostrarCola();

        // Agregar nuevos elementos (demostrar la característica circular)
        System.out.println("\nAgregando nuevos elementos (comportamiento circular):");
        colaCircular.encolar(600);
        colaCircular.encolar(700);

        // Mostrar el estado final
        colaCircular.mostrarCola();

        System.out.println("¿La cola está vacía? " + colaCircular.estaVacia());
        System.out.println("¿La cola está llena? " + colaCircular.estaLlena());
        System.out.println("Tamaño actual: " + colaCircular.tamaño() + "/" + colaCircular.capacidad());
    }
}