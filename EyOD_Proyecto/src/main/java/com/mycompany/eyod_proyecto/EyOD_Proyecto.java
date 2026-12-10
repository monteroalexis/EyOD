package com.mycompany.eyod_proyecto;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class EyOD_Proyecto extends Application {

    Stage ventana;
    VBox panel;

    @Override
    public void start(Stage stage) {
        ventana = stage;
        menuPrincipal();

        ventana.setTitle("Proyecto EyOD");
        ventana.show();
    }

    public void menuPrincipal() {
        panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(30));

        Label titulo = new Label("ESTRUCTURA Y ORGANIZACIÓN DE DATOS");
        titulo.setFont(new Font(22));

        agregarCategoria("Estructuras lineales");
        agregarCategoria("Árboles");
        agregarCategoria("Grafos");
        agregarCategoria("Ordenamiento y búsqueda");

        mostrarVentana(titulo);
    }

    public void agregarCategoria(String nombre) {
        Button boton = new Button(nombre);
        boton.setPrefWidth(300);
        boton.setOnAction(e -> mostrarEjemplos(nombre));
        panel.getChildren().add(boton);
    }

    public void mostrarEjemplos(String categoria) {
        panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(30));

        Label titulo = new Label(categoria);
        titulo.setFont(new Font(24));

        for (int i = 1; i <= 3; i++) {
            int numero = i;
            Button boton = new Button("Ejemplo " + i);
            boton.setPrefWidth(250);
            boton.setOnAction(e ->
                mostrarExplicacion(categoria, numero)
            );
            panel.getChildren().add(boton);
        }

        Button regresar = new Button("Regresar");
        regresar.setOnAction(e -> menuPrincipal());

        panel.getChildren().addAll(titulo, regresar);
        mostrarVentana();
    }

    public void mostrarExplicacion(String categoria, int numero) {
        panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(30));

        Label titulo = new Label("Ejemplo " + numero);
        titulo.setFont(new Font(24));

        Label descripcion = new Label(
            "Categoría: " + categoria +
            "\n\nAquí se colocará la explicación del ejemplo."
        );

        descripcion.setFont(new Font(16));

        Button regresar = new Button("Regresar");
        regresar.setOnAction(e -> mostrarEjemplos(categoria));

        panel.getChildren().addAll(titulo, descripcion, regresar);
        mostrarVentana();
    }

    public void mostrarVentana(Label titulo) {
        panel.getChildren().add(0, titulo);
        mostrarVentana();
    }

    public void mostrarVentana() {
        Scene escena = new Scene(panel, 700, 500);
        ventana.setScene(escena);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
