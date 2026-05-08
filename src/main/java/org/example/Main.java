package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        ComboBox <String> comboBox = new ComboBox<>();
        comboBox.getItems().addAll("Francia", "Mauritania", "Laos",
                "Finlandia", "Esuatini");
        Label label = new Label();
        Button button = new Button("Pulsa para mostrar el país escogido.");
        button.setOnAction(event -> {
            if (comboBox.getValue() != null) {
                label.setText("Has seleccionado: " + comboBox.getValue());
            } else {
                label.setText("Por favor, selecciona una opción.");
            }
        });

        VBox vbox = new VBox(button, comboBox, label);
        Scene scene = new Scene(vbox, 300, 200);

        primaryStage.setTitle("Ejemplo de comboBox de JavaFX.");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
