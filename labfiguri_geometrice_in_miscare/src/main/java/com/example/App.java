package com.example;




import java.util.Random;

import javafx.animation.Animation;
import javafx.animation.FillTransition;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.StrokeTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.shape.*;
import javafx.scene.Group;

public class App extends Application{
    static Stage stage;
    static Scene scene;
    static Pane pane, pane2;

    



    Polygon polygon(){
        Polygon polygon = new Polygon();
        polygon.getPoints().addAll(
            100.0, 50.0,  // Point 1 (x, y)
            200.0, 100.0, // Point 2 (x, y)
            150.0, 200.0, // Point 3 (x, y)
            50.0, 150.0,   // Point 4 (x, y)
            10.0, 20.0 // Point 5
        );
        polygon.setFill(Color.RED);

        return polygon;
    }

    Ellipse ellipse(){
        Ellipse ellipse = new Ellipse(400.0f, 240.0f, 300.0f, 160.f);

        return ellipse;
    }

    Arc arc(){
        Arc arc = new Arc();
        arc.setCenterX(600);
        arc.setCenterY(450);
        arc.setRadiusX(200);
        arc.setRadiusY(100);
        arc.setStartAngle(45);
        arc.setLength(270);
        arc.setType(ArcType.ROUND);
        arc.setFill(Color.YELLOW);
        return arc;
    }





    Rectangle drawGrass(){
        Rectangle grass = new Rectangle(0, 400, 800, 200); 
        grass.setFill(Color.GREEN);

        return grass;
    }

    Circle drawSun(){
        Circle sun = new Circle();
        sun.setCenterX(700);
        sun.setCenterY(100);
        sun.setRadius(50);
        sun.setFill(Color.YELLOW);

        return sun;
    }

    Path drawSunRays(){
        Path rays = new Path();
        rays.setFill(Color.YELLOW);
        rays.setStroke(Color.YELLOW);
        rays.getElements().addAll(
            new MoveTo(700, 30),
            new LineTo(710, 60),
            new MoveTo(780, 100),
            new LineTo(740, 110),
            new MoveTo(700, 180),
            new LineTo(690, 140),
            new MoveTo(620, 100),
            new LineTo(660, 90),
            new MoveTo(750, 50),
            new LineTo(730, 80),
            new MoveTo(650, 150),
            new LineTo(670, 120),
            new MoveTo(650, 50),
            new LineTo(670, 80),
            new MoveTo(750, 150),
            new LineTo(730, 120)
        );
        
        return rays;
    }

    Ellipse drawCloud(double centerX, double centerY){
        Ellipse cloud = new Ellipse();
        cloud.setCenterX(centerX);
        cloud.setCenterY(centerY);
        cloud.setRadiusX(60);
        cloud.setRadiusY(40);
        cloud.setFill(Color.LIGHTGRAY);
        return cloud;
    }

    


    Rectangle drawHouse(){
        Rectangle house = new Rectangle(300, 300, 200, 150);
        house.setFill(Color.GRAY);
        return house;
    }
    Polygon drawRoof(){
        Polygon roof = new Polygon();
        roof.getPoints().addAll(
            250.0, 300.0,
            550.0, 300.0,
            400.0, 200.0
        );
        roof.setFill(Color.rgb(41, 41, 41));
        return roof;
    }
    Rectangle drawDoor(){
        Rectangle door = new Rectangle(375, 370, 50, 80);
        door.setFill(Color.rgb(255, 190, 110));
        return door;
    }
    Rectangle drawDoorHandle(){
        Rectangle handle = new Rectangle(410, 410, 10, 5);
        handle.setFill(Color.BROWN);
        return handle;
    }
    Rectangle drawWindow(){
        Rectangle window = new Rectangle(320, 320, 40, 40);
        window.setFill(Color.LIGHTBLUE);
        return window;
    }
    Rectangle drawWindow2(){
        Rectangle window = new Rectangle(440, 320, 40, 40);
        window.setFill(Color.LIGHTBLUE);
        return window;
    }
    Shape drawFlowerPetal1(){
        Ellipse flower = new Ellipse();
        flower.setCenterX(100);
        flower.setCenterY(500);
        flower.setRadiusX(10);
        flower.setRadiusY(20);
        flower.setFill(Color.PINK);
        return flower;
    }
    Shape drawFlowerPetal2(){
        Ellipse flower = new Ellipse();
        flower.setCenterX(120);
        flower.setCenterY(520);
        flower.setRadiusX(10);
        flower.setRadiusY(20);
        flower.setFill(Color.PINK);
        flower.setRotate(45);
        return flower;
    }
    Shape drawFlowerPetal3(){
        Ellipse flower = new Ellipse();
        flower.setCenterX(80);
        flower.setCenterY(520);
        flower.setRadiusX(10);
        flower.setRadiusY(20);
        flower.setFill(Color.PINK);
        flower.setRotate(-45);
        return flower;
    }
    Shape drawFlowerCenter(){
        Circle center = new Circle();
        center.setCenterX(100);
        center.setCenterY(510);
        center.setRadius(10);
        center.setFill(Color.YELLOW);
        return center;
    }
    Pane drawFlower(double x, double y){
        Pane flower = new Pane();
        flower.setLayoutX(x);
        flower.setLayoutY(y);


        flower.getChildren().addAll(
            drawFlowerPetal1(),
            drawFlowerPetal2(),
            drawFlowerPetal3(),
            drawFlowerCenter()
        );
        return flower;
    }

    Random rand = new Random();
    Timeline rain(Pane pane){
        Timeline rainTimeline = new Timeline(new KeyFrame(Duration.millis(10), e -> {
            // Creează o picătură
            Line drop = new Line();
            double startX = rand.nextDouble() * pane.getWidth();
            double startY = -10;
            drop.setStartX(startX);
            drop.setStartY(startY);
            drop.setEndX(startX);
            drop.setEndY(startY + 15);
            // drop.setStroke(Color.rgb(0, 242, 255));
            drop.setStroke(Color.LIGHTBLUE);
            drop.setStrokeWidth(2);
            drop.setOpacity(0.8);

            pane.getChildren().add(drop);

            // Animația căderii
            TranslateTransition fall = new TranslateTransition(Duration.seconds(1 + rand.nextDouble()), drop);
            fall.setFromY(0);
            fall.setToY(pane.getHeight() + 20);
            fall.setInterpolator(Interpolator.LINEAR);

            // După ce cade, se elimină
            fall.setOnFinished(ev -> pane.getChildren().remove(drop));
            fall.play();
        }));
        rainTimeline.setCycleCount(Animation.INDEFINITE);

        return rainTimeline;
    }
    
    @SuppressWarnings("exports")
    @Override
    public void start(Stage stage) throws Exception {
        App.stage = stage;
        stage.setWidth(800);
        stage.setHeight(600);
        stage.setTitle("Sarcina Individuala - Figuri Geometrice");
        pane = new Pane();
        pane2 = new Pane();
        scene = new Scene(pane2);
        stage.setScene(scene);
        stage.setResizable(false);
        

        
        pane.getChildren().addAll(polygon());
        pane.getChildren().addAll(ellipse());
        pane.getChildren().addAll(arc());

        

        
        Group cloud1 = new Group(
            drawCloud(400, 50),
            drawCloud(450, 80),
            drawCloud(350, 70)
        );
        Group cloud2 = new Group(
            drawCloud(150, 50),
            drawCloud(100, 80),
            drawCloud(190, 70)
        );

        cloud2.setLayoutX(cloud2.getLayoutX() - 300);
        


        Timeline timeline = new Timeline(
            new KeyFrame(Duration.millis(10), e -> {
                cloud1.setLayoutX(cloud1.getLayoutX() + 1);
                if (cloud1.getLayoutX() > 600) {
                    cloud1.setLayoutX(-500);
                }
                cloud2.setLayoutX(cloud2.getLayoutX() + 1);
                if (cloud2.getLayoutX() > 800) {
                    cloud2.setLayoutX(-300);
                }
            })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        
        Circle sun = drawSun();
        Path sunRays = drawSunRays();
        Rectangle bg = new Rectangle(stage.getWidth(), stage.getHeight(), Color.SKYBLUE);

        

        pane2.setOnMouseClicked(e -> {
            




            pane2.setDisable(true);

            FillTransition sun_to_moon = new FillTransition(
                Duration.millis(1000), 
                sun, 
                Color.YELLOW, 
                Color.GRAY
            );
            FillTransition moon_to_sun = new FillTransition(
                Duration.millis(1000), 
                sun, 
                Color.GRAY, 
                Color.YELLOW
            );  
            StrokeTransition rays_to_nights = new StrokeTransition(
                Duration.millis(1000),
                sunRays,
                Color.YELLOW,
                Color.TRANSPARENT
            );
            StrokeTransition rays_to_day = new StrokeTransition(
                Duration.millis(1000),
                sunRays,
                Color.TRANSPARENT,
                Color.YELLOW
            );
            FillTransition night_to_day = new FillTransition(
                Duration.millis(1000),
                bg,
                Color.rgb(71, 71, 71),
                Color.SKYBLUE
            );
            FillTransition day_to_night = new FillTransition(
                Duration.millis(1000),
                bg,
                Color.SKYBLUE,
                Color.rgb(71, 71, 71)
            );
            
            
            if (sun.getFill() == Color.YELLOW) {
                sun_to_moon.play();
                rays_to_nights.play();
                day_to_night.play();


                day_to_night.setOnFinished(event -> pane2.setDisable(false));
            } else {
                moon_to_sun.play();
                rays_to_day.play();
                night_to_day.play();

                night_to_day.setOnFinished(event -> pane2.setDisable(false));
            }
        });



        Timeline rain = rain(pane2);


        cloud1.setOnMouseClicked(event -> {
            if(rain.getStatus() == Animation.Status.RUNNING)
                rain.stop();
            else
                rain.play();
            
            event.consume();
        });
        cloud2.setOnMouseClicked(event -> {
            if(rain.getStatus() == Animation.Status.RUNNING)
                rain.stop();
            else
                rain.play();
            
            event.consume();
        });

        

        
            
            
        
        pane2.getChildren().addAll(
            bg,
            drawGrass(),
            drawHouse(),
            drawRoof(),
            drawDoor(),
            drawDoorHandle(),
            drawWindow(),
            drawWindow2(),
            
            drawFlower(100, -40),
            drawFlower(300, 20),
            drawFlower(600, -70),
            sunRays,
            sun,
            cloud1,
            cloud2
        );

        
        
        
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
