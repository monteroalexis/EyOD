package com.mycompany.eyod_proyecto;

import java.util.*;

public class BackendGrafos {

    public ResultadoEjemplo obtenerEjemplo(int numero) {
        switch (numero) {
            case 1: return ejemploListaAdyacencia();
            case 2: return ejemploBFS();
            case 3: return ejemploDFS();
            default: return new ResultadoEjemplo("Error", "Ejemplo no válido", "");
        }
    }

    private Map<String, List<String>> crearGrafoEjemplo() {
        Map<String, List<String>> grafo = new LinkedHashMap<>();
        grafo.put("A", Arrays.asList("B", "C"));
        grafo.put("B", Arrays.asList("A", "D"));
        grafo.put("C", Arrays.asList("A", "D"));
        grafo.put("D", Arrays.asList("B", "C"));
        return grafo;
    }

    // Ejemplo 1: Lista de Adyacencia (Conexiones entre nodos)
    private ResultadoEjemplo ejemploListaAdyacencia() {
        Map<String, List<String>> grafo = crearGrafoEjemplo();
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, List<String>> entrada : grafo.entrySet()) {
            sb.append("Nodo ").append(entrada.getKey())
              .append(" conectado con -> ").append(entrada.getValue()).append("\n");
        }

        return new ResultadoEjemplo(
                "Ejemplo 1: Lista de Adyacencia",
                "Representa un grafo guardando para cada vértice la lista de sus vértices vecinos conectados.",
                sb.toString().trim()
        );
    }

    // Ejemplo 2: Búsqueda en Anchura (BFS)
    private ResultadoEjemplo ejemploBFS() {
        Map<String, List<String>> grafo = crearGrafoEjemplo();
        Queue<String> cola = new LinkedList<>();
        Set<String> visitados = new LinkedHashSet<>();

        cola.offer("A");
        visitados.add("A");

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            for (String vecino : grafo.get(actual)) {
                if (visitados.add(vecino)) {
                    cola.offer(vecino);
                }
            }
        }

        return new ResultadoEjemplo(
                "Ejemplo 2: Recorrido en Anchura (BFS)",
                "Explora el grafo por capas desde el nodo inicial 'A' usando una cola para visitar vecinos cercanos primero.",
                "Inicio en: A\nOrden de visita BFS: " + visitados
        );
    }

    // Ejemplo 3: Búsqueda en Profundidad (DFS)
    private ResultadoEjemplo ejemploDFS() {
        Map<String, List<String>> grafo = crearGrafoEjemplo();
        Set<String> visitados = new LinkedHashSet<>();
        explorarDFS("A", grafo, visitados);

        return new ResultadoEjemplo(
                "Ejemplo 3: Recorrido en Profundidad (DFS)",
                "Avanza por cada rama del grafo tan lejos como sea posible antes de retroceder (recursión).",
                "Inicio en: A\nOrden de visita DFS: " + visitados
        );
    }

    private void explorarDFS(String nodo, Map<String, List<String>> grafo, Set<String> visitados) {
        visitados.add(nodo);
        for (String vecino : grafo.get(nodo)) {
            if (!visitados.contains(vecino)) {
                explorarDFS(vecino, grafo, visitados);
            }
        }
    }
}
