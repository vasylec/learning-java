package com.example;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AnimationExample extends Application {

    private static Scene scene;
    private static Pane pane;
    boolean anim = false;

    @SuppressWarnings("exports")
    @Override
    public void start(Stage stage) {
        pane = new Pane();
        scene = new Scene(pane);


        Rectangle rect = new Rectangle(50, 50, Color.TOMATO);
        rect.setX(20);
        rect.setY(100);
        rect.setOpacity(0.5);

        Circle circle = new Circle(10, Color.CHOCOLATE);
        circle.setCenterX(400);
        circle.setCenterY(300);
        circle.setOpacity(0.2);
        


        ImageView imageView = new ImageView(getClass().getResource("/com/example/shuriken.png").toExternalForm());
        ImageView imageView1 = new ImageView(getClass().getResource("/com/example/shuriken.png").toExternalForm());
        ImageView imageView2 = new ImageView(getClass().getResource("/com/example/shuriken.png").toExternalForm());
        ImageView imageView3 = new ImageView(getClass().getResource("/com/example/shuriken.png").toExternalForm());
        ImageView imageView4 = new ImageView(getClass().getResource("/com/example/shuriken.png").toExternalForm());
        ImageView copac = new ImageView(getClass().getResource("/com/example/copac.png").toExternalForm());
        copac.setX(450);
        // copac.setY(300);
        copac.setFitWidth(600);
        copac.setFitHeight(600);
        
        imageView.setX(-100);
        imageView.setY(400);
        imageView.setFitWidth(50);
        imageView.setFitHeight(50);

        imageView1.setX(-100);
        imageView1.setY(400);
        imageView1.setFitWidth(50);
        imageView1.setFitHeight(50);

        imageView2.setX(-100);
        imageView2.setY(400);
        imageView2.setFitWidth(50);
        imageView2.setFitHeight(50);

        imageView3.setX(-100);
        imageView3.setY(400);
        imageView3.setFitWidth(50);
        imageView3.setFitHeight(50);

        imageView4.setX(-100);
        imageView4.setY(400);
        imageView4.setFitWidth(50);
        imageView4.setFitHeight(50);


        KeyValue kv1 = new KeyValue(rect.xProperty(), 350);
        KeyValue kv2 = new KeyValue(rect.fillProperty(), Color.STEELBLUE);
        KeyFrame kf1 = new KeyFrame(Duration.seconds(6), kv1, kv2);



        // Timeline timeline = new Timeline(kf1);


        Timeline timeline = new Timeline(

            new KeyFrame(Duration.seconds(0.8), 
                new KeyValue(imageView.rotateProperty(), 2360),
                new KeyValue(imageView.xProperty(), 650)
            ),

            new KeyFrame(Duration.seconds(0.8),
                new KeyValue(imageView1.rotateProperty(), 0),
                new KeyValue(imageView1.xProperty(), -100),
                new KeyValue(imageView1.yProperty(), 400)
            ),

            new KeyFrame(Duration.seconds(1.6), 
                new KeyValue(imageView1.rotateProperty(), 2360),
                new KeyValue(imageView1.xProperty(), 650),
                new KeyValue(imageView1.yProperty(), 100)
            ),

            new KeyFrame(Duration.seconds(1.6),
                new KeyValue(imageView2.rotateProperty(), 0),
                new KeyValue(imageView2.xProperty(), -100),
                new KeyValue(imageView2.yProperty(), 400)
            ),

            new KeyFrame(Duration.seconds(2),
                new KeyValue(imageView2.rotateProperty(), 2360),
                new KeyValue(imageView2.xProperty(), 650),
                new KeyValue(imageView2.yProperty(), 300)
            ),

            new KeyFrame(Duration.seconds(2),
                new KeyValue(imageView3.rotateProperty(), 0),
                new KeyValue(imageView3.xProperty(), -100),
                new KeyValue(imageView3.yProperty(), 400)
            ),

            new KeyFrame(Duration.seconds(2.3),
                new KeyValue(imageView3.rotateProperty(), 2360),
                new KeyValue(imageView3.xProperty(), 650),
                new KeyValue(imageView3.yProperty(), 450)
            ),

            new KeyFrame(Duration.seconds(2.3),
                new KeyValue(imageView4.rotateProperty(), 0),
                new KeyValue(imageView4.xProperty(), -100),
                new KeyValue(imageView4.yProperty(), 400)
            ),

            new KeyFrame(Duration.seconds(2.7),
                new KeyValue(imageView4.rotateProperty(), 2360),
                new KeyValue(imageView4.xProperty(), 650),
                new KeyValue(imageView4.yProperty(), 350)
            ),




            new KeyFrame(Duration.seconds(2), 
                new KeyValue(rect.yProperty(), 500),
                new KeyValue(rect.fillProperty(), Color.AQUA)
            ),

                
            new KeyFrame(Duration.seconds(5),
                new KeyValue(rect.xProperty(), 700),
                new KeyValue(rect.fillProperty(), Color.STEELBLUE)
            )
        );



        timeline.setCycleCount(1);
        timeline.setAutoReverse(false);
        // timeline.play();


        Timeline circleTimeline = new Timeline(
            new KeyFrame(Duration.seconds(0),
                new KeyValue(circle.radiusProperty(), 10)
            ),
            new KeyFrame(Duration.seconds(0.8),
                new KeyValue(circle.radiusProperty(), 60)
            )
        );


        circleTimeline.setCycleCount(Timeline.INDEFINITE);
        circleTimeline.setAutoReverse(true);
        circleTimeline.play();
        

        Button button = new Button();
        Button button2 = new Button();
        button.setText("Start/Stop Animation");
        button2.setText("Reset Animation");

        button.setLayoutX(350);
        button.setLayoutY(530);
        button2.setLayoutX(240);
        button2.setLayoutY(530);

        button.setOnAction(e -> {
            if (anim == false) {
                anim = true;
                timeline.play();
                circleTimeline.pause();
            } else {
                anim = false;
                timeline.pause();
                circleTimeline.play();
            }
        });

        button2.setOnAction(e -> {
            anim = false;
            timeline.stop();
            circleTimeline.play();

            imageView.setX(-100);
            imageView.setY(400);
            
            imageView1.setX(-100);
            imageView1.setY(400);

            imageView2.setX(-100);
            imageView2.setY(400);

            imageView4.setX(-100);
            imageView4.setY(400);

            imageView3.setX(-100);
            imageView3.setY(400);

            rect.setX(20);
            rect.setY(100);
            rect.setFill(Color.TOMATO);
        });




        pane.getChildren().addAll(
            rect,
            imageView,
            imageView1,
            imageView2,
            imageView3,
            imageView4,
            copac,
            circle,
            button,
            button2
        );
        


        stage.setScene(scene);
        stage.setWidth(800);
        stage.setHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}