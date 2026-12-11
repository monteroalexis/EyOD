package com.mycompany.eyod_proyecto;

import java.util.LinkedList;
import java.util.Queue;

public class BackendArboles {

    private static class Nodo {
        int valor;
        Nodo izq, der;
        Nodo(int valor) { this.valor = valor; }
    }

    public ResultadoEjemplo obtenerEjemplo(int numero) {
        switch (numero) {
            case 1: return ejemploBusquedaBST();
            case 2: return ejemploInOrden();
            case 3: return ejemploPorNiveles();
            default: return new ResultadoEjemplo("Error", "Ejemplo no válido", "");
        }
    }

    private Nodo construirArbolBase() {
        Nodo raiz = new Nodo(50);
        raiz.izq = new Nodo(30);
        raiz.der = new Nodo(70);
        raiz.izq.izq = new Nodo(20);
        raiz.izq.der = new Nodo(40);
        return raiz;
    }

    // Ejemplo 1: Búsqueda en Árbol Binario de Búsqueda (BST)
    private ResultadoEjemplo ejemploBusquedaBST() {
        Nodo actual = construirArbolBase();
        int buscado = 40;
        boolean encontrado = false;
        StringBuilder ruta = new StringBuilder();

        while (actual != null) {
            ruta.append(actual.valor).append(" -> ");
            if (buscado == actual.valor) {
                encontrado = true;
                break;
            }
            actual = (buscado < actual.valor) ? actual.izq : actual.der;
        }

        String salida = "Árbol BST (Raíz: 50 | Izq: 30 [20, 40] | Der: 70)"
                + "\nBuscando valor: " + buscado
                + "\nRuta recorrida: " + ruta + (encontrado ? "ENCONTRADO" : "NO EXISTE");

        return new ResultadoEjemplo(
                "Ejemplo 1: Búsqueda en BST",
                "En un Árbol Binario de Búsqueda, los valores menores van a la izquierda y los mayores a la derecha.",
                salida
        );
    }

    // Ejemplo 2: Recorrido In-Orden (Izquierda - Raíz - Derecha)
    private ResultadoEjemplo ejemploInOrden() {
        Nodo raiz = construirArbolBase();
        StringBuilder resultado = new StringBuilder();
        recorrerInOrden(raiz, resultado);

        String salida = "Recorrido In-Orden (Izquierda -> Raíz -> Derecha):"
                + "\nResultado ordenado: " + resultado.toString().trim();

        return new ResultadoEjemplo(
                "Ejemplo 2: Recorrido In-Orden",
                "Visita primero el subárbol izquierdo, luego la raíz y al final el subárbol derecho, extrayendo datos ordenados.",
                salida
        );
    }

    private void recorrerInOrden(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            recorrerInOrden(nodo.izq, sb);
            sb.append(nodo.valor).append(" ");
            recorrerInOrden(nodo.der, sb);
        }
    }

    // Ejemplo 3: Recorrido por Niveles (BFS en Árbol)
    private ResultadoEjemplo ejemploPorNiveles() {
        Nodo raiz = construirArbolBase();
        Queue<Nodo> cola = new LinkedList<>();
        cola.offer(raiz);
        StringBuilder niveles = new StringBuilder();

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            niveles.append(actual.valor).append(" ");
            if (actual.izq != null) cola.offer(actual.izq);
            if (actual.der != null) cola.offer(actual.der);
        }

        String salida = "Recorrido de arriba hacia abajo (Nivel por nivel):"
                + "\nOrden de visita: " + niveles.toString().trim();

        return new ResultadoEjemplo(
                "Ejemplo 3: Recorrido por Niveles",
                "Utiliza una cola (FIFO) para visitar todos los nodos de un nivel antes de bajar al siguiente.",
                salida
        );
    }
}
