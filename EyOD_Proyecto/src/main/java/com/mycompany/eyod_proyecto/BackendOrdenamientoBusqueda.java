package com.mycompany.eyod_proyecto;

import java.util.Arrays;

public class BackendOrdenamientoBusqueda {

    public ResultadoEjemplo obtenerEjemplo(int numero) {
        switch (numero) {
            case 1: return ejemploBurbuja();
            case 2: return ejemploSeleccion();
            case 3: return ejemploBusquedaBinaria();
            default: return new ResultadoEjemplo("Error", "Ejemplo no válido", "");
        }
    }

    // Ejemplo 1: Ordenamiento Burbuja (Bubble Sort)
    private ResultadoEjemplo ejemploBurbuja() {
        int[] datos = {8, 3, 5, 1};
        String inicial = Arrays.toString(datos);

        for (int i = 0; i < datos.length - 1; i++) {
            for (int j = 0; j < datos.length - 1 - i; j++) {
                if (datos[j] > datos[j + 1]) {
                    int aux = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = aux;
                }
            }
        }

        String salida = "Arreglo original: " + inicial
                + "\nArreglo ordenado: " + Arrays.toString(datos);

        return new ResultadoEjemplo(
                "Ejemplo 1: Ordenamiento Burbuja (Bubble Sort)",
                "Compara pares de elementos adyacentes y los intercambia si están desordenados hasta ordenar la lista.",
                salida
        );
    }

    // Ejemplo 2: Ordenamiento por Selección (Selection Sort)
    private ResultadoEjemplo ejemploSeleccion() {
        int[] datos = {40, 10, 30, 20};
        String inicial = Arrays.toString(datos);

        for (int i = 0; i < datos.length - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < datos.length; j++) {
                if (datos[j] < datos[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            int aux = datos[i];
            datos[i] = datos[indiceMenor];
            datos[indiceMenor] = aux;
        }

        String salida = "Arreglo original: " + inicial
                + "\nArreglo ordenado: " + Arrays.toString(datos);

        return new ResultadoEjemplo(
                "Ejemplo 2: Ordenamiento por Selección (Selection Sort)",
                "Busca el elemento mínimo en cada pasada y lo coloca en su posición definitiva al inicio.",
                salida
        );
    }

    // Ejemplo 3: Búsqueda Binaria (Binary Search)
    private ResultadoEjemplo ejemploBusquedaBinaria() {
        int[] datos = {10, 20, 30, 40, 50, 60, 70};
        int objetivo = 60;
        int inicio = 0, fin = datos.length - 1, posicion = -1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            if (datos[medio] == objetivo) {
                posicion = medio;
                break;
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        String salida = "Arreglo ordenado: " + Arrays.toString(datos)
                + "\nNúmero buscado: " + objetivo
                + "\nEncontrado en el índice: " + posicion;

        return new ResultadoEjemplo(
                "Ejemplo 3: Búsqueda Binaria (Binary Search)",
                "Sobre un arreglo ordenado, descarta la mitad de los elementos en cada comparación hasta hallar el objetivo.",
                salida
        );
    }
}