package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    
    public static double venit, cheltuieli, economii;
    
    public static List<Double> listc = new ArrayList<Double>();
    public static List<Double> listv = new ArrayList<Double>();
    

    @Override
    public void start(@SuppressWarnings("exports") Stage stage) throws IOException {
        
        
        
        
        
        
        
        
        
        Parent root = FXMLLoader.load(getClass().getResource("/scene.fxml"));
        scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/light.css").toExternalForm());


        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch();
    }

}