package com.mycompany.eyod_proyecto;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class EyOD_Proyecto extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Crear un elemento visual (una etiqueta de texto)
        Label etiqueta = new Label("¡JavaFX funciona correctamente en NetBeans!");

        // 2. Crear un contenedor (panel) y meter la etiqueta dentro
        StackPane raiz = new StackPane(etiqueta);

        // 3. Crear la escena (el contenido interior de la ventana) con ancho y alto
        Scene escena = new Scene(raiz, 450, 250);

        // 4. Configurar la ventana principal (Stage) y mostrarla
        stage.setTitle("Proyecto EyOD - JavaFX");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        // Arranca la aplicación JavaFX
        launch();
    }
}
//HOLA, ESTO FUNFIONA?

