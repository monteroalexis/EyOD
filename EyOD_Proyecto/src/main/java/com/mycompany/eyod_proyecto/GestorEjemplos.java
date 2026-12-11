package com.mycompany.eyod_proyecto;

public class GestorEjemplos {

    private final BackendLineales lineales = new BackendLineales();
    private final BackendOrdenamientoBusqueda ordenamiento = new BackendOrdenamientoBusqueda();
    private final BackendArboles arboles = new BackendArboles();
    private final BackendGrafos grafos = new BackendGrafos();

    public ResultadoEjemplo ejecutar(String categoria, int numero) {
        switch (categoria) {
            case "Estructuras lineales":
                return lineales.obtenerEjemplo(numero);
            case "Ordenamiento y búsqueda":
                return ordenamiento.obtenerEjemplo(numero);
            case "Árboles":
                return arboles.obtenerEjemplo(numero);
            case "Grafos":
                return grafos.obtenerEjemplo(numero);
            default:
                return new ResultadoEjemplo("Error", "Categoría no reconocida.", "");
        }
    }
}