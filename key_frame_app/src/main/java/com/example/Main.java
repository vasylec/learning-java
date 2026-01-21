package com.example;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private Rectangle drawCutieSemafor(){
        Rectangle r = new Rectangle(150, 350);
        r.setLayoutX(300);
        r.setLayoutY(100);
        return r;
    }
    
    private Rectangle drawStand(){
        Rectangle r = new Rectangle(15, 400);
        r.setLayoutX(370);
        r.setLayoutY(300);
        return r;
    }

    private Circle drawRed(){
        Circle c = new Circle(45, Color.RED);
        c.setLayoutX(375);
        c.setLayoutY(180);
        return c;
    }
    private Circle drawYellow(){
        Circle c = new Circle(45, Color.YELLOW);
        c.setLayoutX(375);
        c.setLayoutY(280);
        return c;
    }
    private Circle drawGreen(){
        Circle c = new Circle(45, Color.GREEN);
        c.setLayoutX(375);
        c.setLayoutY(380);
        return c;
    }

    private Button autoButton(){
        Button button = new Button();
        button.setText("Auto");

        button.setLayoutX(10);
        button.setLayoutY(10);

        button.setOnAction(__ -> {
            label.setText("Selected mode: auto");



            if(green_to_red.getStatus() == Timeline.Status.RUNNING || red_to_green.getStatus() == Timeline.Status.RUNNING){
                
                if(green_to_red.getStatus() == Timeline.Status.RUNNING){
                    green_to_red.setOnFinished(e -> {
                        
                        autoTimeline.playFrom(Duration.seconds(12));                      
                    });
                }
                else if(red_to_green.getStatus() == Timeline.Status.RUNNING){
                    red_to_green.setOnFinished(e -> {
                        autoTimeline.play();
                    });
                }
            }
            else{
                if(currentMode == 1){
                    autoTimeline.play();
                }
                else{
                    autoTimeline.playFrom(Duration.seconds(12));
                }

            }


        });

        return button;
    }

    private Button redButton(){
        Button button = new Button();
        button.setText("Red");

        button.setLayoutX(70);
        button.setLayoutY(10);

        button.setOnAction(__ -> {
            
            if(currentMode == 2){
                return;
            }
            else{
                label.setText("Selected mode: manual");
                autoTimeline.stop();
                green_to_red.play();
            }

            currentMode = 2;
        });
        

        
        return button;
    }        
    private Button greenButton(){
        Button button = new Button();
        button.setText("Green");
        
        button.setLayoutX(125);
        button.setLayoutY(10);


        button.setOnAction(__ -> {
            
            
            if(currentMode == 1){
                return;
            }
            else{
                label.setText("Selected mode: manual");
                autoTimeline.stop();
                red_to_green.play();
            }

            currentMode = 1;

        });


        return button;
    }        

    Label label;

    int currentMode = 0; // 0 - auto, 1 - red, 2 - green

    Timeline autoTimeline,green_to_red,red_to_green;
    
    @SuppressWarnings("exports")
    @Override
    public void start( Stage stage) throws Exception {
        stage.setTitle("Semafor");
        stage.setWidth(800);
        stage.setHeight(600);
        Pane pane = new Pane();
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);



        label = new Label();
        label.setText("Selected mode: auto");
        label.setLayoutY(40);
        label.setLayoutX(10);





        Circle red = drawRed();
        Circle yellow = drawYellow();
        Circle green = drawGreen();




        red_to_green = new Timeline();
        red_to_green.setCycleCount(1);
        
        
        
        red_to_green.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO,
                new KeyValue(yellow.opacityProperty(), 0),
                new KeyValue(red.opacityProperty(), 1)
                // new KeyValue(green.opacityProperty(), 0)
            ),

            new KeyFrame(
                Duration.seconds(0.5),
                new KeyValue(red.opacityProperty(), 0)
            ),
            new KeyFrame(
                Duration.seconds(1),
                new KeyValue(red.opacityProperty(), 1)
            ),
            new KeyFrame(
                Duration.seconds(1.5),
                new KeyValue(red.opacityProperty(), 0)
            ),
            new KeyFrame(
                Duration.seconds(2),
                new KeyValue(red.opacityProperty(), 1)
            ),
            new KeyFrame(
                Duration.seconds(2.5),
                new KeyValue(red.opacityProperty(), 0)
            ),
            new KeyFrame(
                Duration.seconds(3),
                new KeyValue(red.opacityProperty(), 1)
            ),
            new KeyFrame(
                Duration.seconds(3.5),
                new KeyValue(red.opacityProperty(), 0)
            ),

            new KeyFrame(
                Duration.seconds(4),
                new KeyValue(red.opacityProperty(), 1)
            ),

            new KeyFrame(Duration.seconds(4),
                new KeyValue(yellow.opacityProperty(), 0)
            ),

            new KeyFrame(
                Duration.seconds(4.1), 
                new KeyValue(yellow.opacityProperty(), 1) 
            ),

            new KeyFrame(
                Duration.seconds(6),
                new KeyValue(green.opacityProperty(), 0),
                new KeyValue(yellow.opacityProperty(), 1),
                new KeyValue(red.opacityProperty(), 1)
            ),
            new KeyFrame(
                Duration.seconds(6.1),
                new KeyValue(green.opacityProperty(), 1),
                new KeyValue(red.opacityProperty(), 0),
                new KeyValue(yellow.opacityProperty(), 0)
            )
        );

        // red_to_green.play();


        yellow.opacityProperty().set(0);
        red.opacityProperty().set(0);
        green.opacityProperty().set(0);

        green_to_red = new Timeline();
        green_to_red.setCycleCount(1);

        green_to_red.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO,
                new KeyValue(green.opacityProperty(), 1),
                new KeyValue(yellow.opacityProperty(), 0),
                new KeyValue(red.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(0.5),
                new KeyValue(green.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(1),
                new KeyValue(green.opacityProperty(), 1)
            ),
            new KeyFrame(Duration.seconds(1.5),
                new KeyValue(green.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(2),
                new KeyValue(green.opacityProperty(), 1)
            ),
            new KeyFrame(Duration.seconds(2.5),
                new KeyValue(green.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(3),
                new KeyValue(green.opacityProperty(), 1)
            ),
            new KeyFrame(Duration.seconds(3.5),
                new KeyValue(green.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(4),
                new KeyValue(green.opacityProperty(), 1)
            ),
            new KeyFrame(Duration.seconds(4.5),
                new KeyValue(green.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(4.5),
                new KeyValue(yellow.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(4.6),
                new KeyValue(yellow.opacityProperty(), 1)
            ),
            new KeyFrame(Duration.seconds(6.5),
                new KeyValue(yellow.opacityProperty(), 1),
                new KeyValue(red.opacityProperty(), 0)
            ),
            new KeyFrame(Duration.seconds(6.6),
                new KeyValue(yellow.opacityProperty(), 0),
                new KeyValue(red.opacityProperty(), 1)
            )
        );


        // green_to_red.play();



        autoTimeline = new Timeline(
            new KeyFrame(Duration.seconds(0), e -> {
                green.opacityProperty().set(1);
                red.opacityProperty().set(0);
                yellow.opacityProperty().set(0);  
                currentMode = 1;              
            }),
            new KeyFrame(Duration.seconds(9), e -> {
                green.opacityProperty().set(1);
                red.opacityProperty().set(0);
                yellow.opacityProperty().set(0);
                green_to_red.playFromStart();
                currentMode = 1;
            }),
            new KeyFrame(Duration.seconds(10), e -> {
                // green.opacityProperty().set(0);
                red.opacityProperty().set(0);
                yellow.opacityProperty().set(0);
                green_to_red.playFromStart();
                currentMode = 2;
            }),
            new KeyFrame(Duration.seconds(12), e -> {
                // green.opacityProperty().set(0);
                red.opacityProperty().set(1);
                currentMode = 2;
            }),
            new KeyFrame(Duration.seconds(17), e -> {
                green.opacityProperty().set(0);
                currentMode = 2;
            }),
            new KeyFrame(Duration.seconds(20), e -> {
                red.opacityProperty().set(1);
                yellow.opacityProperty().set(0);
                red_to_green.playFromStart();
                currentMode = 2;
            }),
            new KeyFrame(Duration.seconds(20.1), e -> {
                green.opacityProperty().set(1);
                currentMode = 1;
            })
        );
        autoTimeline.setCycleCount(Timeline.INDEFINITE);
        autoTimeline.play();



        pane.getChildren().addAll(
            label,
            drawCutieSemafor(),
            drawStand(),
            red,
            yellow,
            green,
            autoButton(),
            redButton(),
            greenButton()
        );




    }
    

    public static void main(String[] args) {
        launch(args);
    }

}
