package com.mycompany.eyod_proyecto;

public class ResultadoEjemplo {
    private final String titulo;
    private final String explicacion;
    private final String salidaEjecucion;

    public ResultadoEjemplo(String titulo, String explicacion, String salidaEjecucion) {
        this.titulo = titulo;
        this.explicacion = explicacion;
        this.salidaEjecucion = salidaEjecucion;
    }

    public String getTitulo() { return titulo; }
    public String getExplicacion() { return explicacion; }
    public String getSalidaEjecucion() { return salidaEjecucion; }
}