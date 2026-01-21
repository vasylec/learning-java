package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class preMain extends Application {

    @Override
    @SuppressWarnings("exports")
    public void start(Stage primaryStage) {
        Pane pane = new Pane();
        Scene scene = new Scene(pane, 400, 200);

        Label label = new Label("Selectati tipul de fisier care doriti sa fie incarcat:");
        Button csv = new Button("CSV");
        Button json = new Button("JSON");
        pane.getChildren().addAll(label, csv, json);

        label.setLayoutX(30);
        label.setLayoutY(50);

        csv.setLayoutY(100);
        json.setLayoutY(100);

        csv.setLayoutX(100);
        json.setLayoutX(250);

        csv.setOnAction(e -> {
            Main.selectedFileType = "csv";
            openMain(primaryStage);
            System.out.println("Se citeste din fisier CSV");
        });
        
        json.setOnAction(e -> {
            Main.selectedFileType = "json";
            openMain(primaryStage);
            System.out.println("Se citeste din fisier JSON");
        });

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void openMain(Stage oldStage) {
        oldStage.hide();
        try {
            new Main().start(new Stage());  // lansăm manual Main
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
