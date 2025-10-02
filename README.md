# Actividad Semana 8 - Estructuras de Datos en Java

Este proyecto implementa tres estructuras de datos fundamentales en Java con comentarios explicativos detallados.
## 📋 Contenido

### 1. Pila de Enteros con ArrayDeque
- **Principio**: LIFO (Last In, First Out)
- **Implementación**: Usa `ArrayDeque` de Java Collections
- **Operaciones**: apilar, desapilar, verTope, estaVacia, tamaño, mostrarPila

### 2. Cola de Cadenas con LinkedList  
- **Principio**: FIFO (First In, First Out)
- **Implementación**: Usa `LinkedList` de Java Collections
- **Operaciones**: encolar, desencolar, verFrente, estaVacia, tamaño, mostrarCola

### 3. Cola Circular de Enteros con Arreglo Fijo
- **Principio**: FIFO con reutilización de memoria
- **Implementación**: Arreglo fijo con índices circulares
- **Operaciones**: encolar, desencolar, verFrente, estaVacia, estaLlena, tamaño, capacidad, mostrarCola

## 🚀 Cómo ejecutar

### Requisitos
- Java 17 o superior
- Maven 3.6 o superior

### Comandos
```bash
# Compilar el proyecto
mvn compile

# Ejecutar la demostración
mvn exec:java -Dexec.mainClass="org.example.Main"

# Compilar y ejecutar en un solo comando
mvn compile exec:java -Dexec.mainClass="org.example.Main"
```

## 📁 Estructura del Proyecto

```
src/
├── main/
│   └── java/
│       └── org/
│           └── example/
│               ├── Main.java                    # Clase principal con demostraciones
│               ├── PilaEnteros.java            # Pila con ArrayDeque
│               ├── ColaCadenas.java            # Cola con LinkedList
│               └── ColaCircularEnteros.java    # Cola circular con arreglo fijo
└── test/
    └── java/
```

## 🔍 Características Destacadas

- **Comentarios explicativos** en cada clase y método
- **Demostraciones interactivas** en la clase Main
- **Manejo de casos especiales** (cola vacía, cola llena, etc.)
- **Implementaciones eficientes** con complejidad O(1) para operaciones básicas
- **Código limpio** siguiendo buenas prácticas de Java

## 📚 Conceptos Implementados

- **LIFO vs FIFO**: Diferencias entre pilas y colas
- **ArrayDeque**: Ventajas para implementar pilas y colas
- **LinkedList**: Lista doblemente enlazada eficiente
- **Cola Circular**: Optimización de memoria con arreglos fijos
- **Índices circulares**: Manejo de wraparound en arreglos

## 🎯 Objetivos de Aprendizaje

- Comprender las diferencias entre estructuras de datos lineales
- Implementar operaciones básicas con diferentes enfoques
- Analizar ventajas y desventajas de cada implementación
- Aplicar conceptos de abstracción de datos
