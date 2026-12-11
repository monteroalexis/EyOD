package com.mycompany.eyod_proyecto;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BackendLineales {

    public ResultadoEjemplo obtenerEjemplo(int numero) {
        switch (numero) {
            case 1: return ejemploArreglo();
            case 2: return ejemploPila();
            case 3: return ejemploCola();
            default: return new ResultadoEjemplo("Error", "Ejemplo no válido", "");
        }
    }

    // Ejemplo 1: Arreglo unidimensional (recorrido y suma)
    private ResultadoEjemplo ejemploArreglo() {
        int[] calificaciones = {85, 90, 78, 92};
        int suma = 0;
        for (int cal : calificaciones) {
            suma += cal;
        }
        double promedio = (double) suma / calificaciones.length;

        String salida = "Arreglo: " + Arrays.toString(calificaciones)
                + "\nSuma total: " + suma
                + "\nPromedio: " + promedio;

        return new ResultadoEjemplo(
                "Ejemplo 1: Arreglo Estático",
                "Estructura de tamaño fijo en memoria contigua. Se accede por índice en O(1) y se recorre en O(n).",
                salida
        );
    }

    // Ejemplo 2: Pila (LIFO - Último en entrar, primero en salir)
    private ResultadoEjemplo ejemploPila() {
        int[] pila = new int[3];
        int tope = -1;

        // Push (apilar)
        pila[++tope] = 10;
        pila[++tope] = 20;
        pila[++tope] = 30;

        // Pop (desapilar el último elemento: 30)
        int elementoSacado = pila[tope--];

        String salida = "Elementos apilados (push): 10 -> 20 -> 30"
                + "\nElemento extraído con pop(): " + elementoSacado
                + "\nNuevo tope de la pila: " + pila[tope];

        return new ResultadoEjemplo(
                "Ejemplo 2: Pila (Stack - LIFO)",
                "Estructura LIFO (Last-In, First-Out). Las inserciones y extracciones ocurren únicamente por el tope.",
                salida
        );
    }

    // Ejemplo 3: Cola (FIFO - Primero en entrar, primero en salir)
    private ResultadoEjemplo ejemploCola() {
        Queue<String> cola = new LinkedList<>();
        cola.offer("Turno 1 - Ana");
        cola.offer("Turno 2 - Luis");
        cola.offer("Turno 3 - Sofía");

        String atendido = cola.poll(); // Saca al primero que llegó

        String salida = "Cola inicial: [Turno 1 - Ana, Turno 2 - Luis, Turno 3 - Sofía]"
                + "\nAtendido (poll): " + atendido
                + "\nCola restante: " + cola;

        return new ResultadoEjemplo(
                "Ejemplo 3: Cola (Queue - FIFO)",
                "Estructura FIFO (First-In, First-Out). El primer elemento insertado es el primero en ser atendido.",
                salida
        );
    }
}