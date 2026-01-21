package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.input.KeyCode;
import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        Rectangle rect = new Rectangle(200, 200);
        Image texture = new Image("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQQ2iPnqY4JPhEfqoacpRW2-affS96J70H0Sw&s"); 
        rect.setFill(new ImagePattern(texture));

        
        RotateTransition rotate = new RotateTransition(Duration.seconds(3), rect);
        rotate.setByAngle(360);
        rotate.setCycleCount(RotateTransition.INDEFINITE);
        rotate.play();

        
        StackPane root = new StackPane(rect);
        Scene scene = new Scene(root, 400, 400);

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                if (rotate.getStatus() == javafx.animation.Animation.Status.RUNNING) {
                    rotate.pause();
                } else {
                    rotate.play();
                }
            }
        });

        primaryStage.setTitle("Rectangle cu RotateTransition și Textură");
        primaryStage.setScene(scene);
        primaryStage.show();

     
        // scene.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
