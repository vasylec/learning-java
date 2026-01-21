package com.example;

import javafx.animation.Animation;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.Line;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;


public class App extends Application {

    private static Scene scene;
    private static Scene scene2;
    private boolean usingSpiral = true;

    private Path createSpiralPath(double cx, double cy, double maxTheta, double a, double b) {
        Path p = new Path();
        double step = 0.15; // mic pentru o spirală netedă
        boolean first = true;
        for (double theta = 0; theta <= maxTheta; theta += step) {
            double r = a + b * theta;
            double x = cx + r * Math.cos(theta);
            double y = cy + r * Math.sin(theta);
            if (first) {
                p.getElements().add(new MoveTo(x, y));
                first = false;
            } else {
                p.getElements().add(new LineTo(x, y));
            }
        }
        return p;
    }

    /**
     * Creeaza o imagine de test (un cerc cu gradient) ca Image local
     */
    private Image makeSampleImage(int w, int h) {
        Canvas canvas = new Canvas(w, h);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.web("#ffcc33"));
        gc.fillOval(0, 0, w, h);
        gc.setFill(Color.web("#ff7a00", 0.6));
        gc.fillOval(w*0.15, h*0.15, w*0.7, h*0.7);
        gc.setStroke(Color.rgb(0,0,0,0.2));
        gc.strokeOval(0, 0, w, h);
        WritableImage wi = new WritableImage(w, h);
        canvas.snapshot(null, wi);
        return wi;
    }

    @Override
    @SuppressWarnings("exports")
    public void start(Stage stage) throws IOException {
        Image image = new Image("https://cdn.creazilla.com/cliparts/3154543/arrow-clipart-lg.png");
        ImageView imageView = new ImageView(image);
        imageView.setScaleX(-1);
        
        Line path = new Line(50,50,350,50);        
        
        Circle circle = new Circle(50,50,10, Color.RED);
        Circle circle2 = new Circle(50,150,10, Color.BLUE);
        

        PathTransition transition = new PathTransition();
        
        transition.setNode(circle);
        transition.setPath(path);

        transition.setCycleCount(Timeline.INDEFINITE);
        transition.setAutoReverse(true);
        
        
        

        Path path2 = new Path();
        path2.getElements().add(new MoveTo(50,150));
        path2.getElements().add(new CubicCurveTo(150,50,250,250,350,150));
        path2.setStroke(Color.GRAY);
        path2.setStrokeWidth(2);

        PathTransition transition2 = new PathTransition();
        transition2.setNode(circle2);
        transition2.setPath(path2);

        transition2.setCycleCount(Timeline.INDEFINITE);
        transition2.setAutoReverse(true);

        
        
        
        Label titlu = new Label("Animatie pe cale");
        Button startBtn = new Button("Start");
        startBtn.setOnAction(e -> {
            transition.play();
            transition2.play();
            
        });
        Button stopBtn = new Button("Stop");
        stopBtn.setOnAction(e -> {
            transition.pause();
            transition2.pause();
        });
    

        Button changeScene = new Button("Schimba Scena");
        changeScene.setOnAction(e -> stage.setScene(scene2));
        changeScene.setLayoutX(30);

        
        Pane pane2 = new Pane();
        scene2 = new Scene(pane2, 600 ,400);
        
        imageView.setFitWidth(64);
        imageView.setFitHeight(64);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);
        imageView.setTranslateX(600 / 2.0);
        imageView.setTranslateY(400 / 2.0);
        Button inapoi = new Button("Inapoi");
        inapoi.setOnAction(e -> stage.setScene(scene));
        inapoi.setLayoutX(10);
        inapoi.setLayoutY(10);



        ////////////////////
        Group centerGroup = new Group();
        Path path3 = createSpiralPath(600/2, 400/2, 3 * Math.PI, 12.0, 6.0); // spirală
        path3.setStroke(Color.rgb(100, 100, 240, 0.5));
        path3.setStrokeWidth(2);
        path3.setFill(null);

        Circle circlePath = new Circle(600/2, 400/2, 180);
        circlePath.setStroke(Color.rgb(240, 100, 100, 0.5));
        circlePath.setStrokeWidth(2);
        circlePath.setFill(null);

        centerGroup.getChildren().addAll(path, imageView);

        PathTransition pathTransition = new PathTransition();
        pathTransition.setDuration(Duration.seconds(10));
        pathTransition.setInterpolator(Interpolator.LINEAR);
        pathTransition.setNode(imageView);
        pathTransition.setPath(path);
        pathTransition.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
        pathTransition.setCycleCount(Animation.INDEFINITE);
        pathTransition.setAutoReverse(false);
        pathTransition.play();

        Glow glow = new Glow(0.0);
        imageView.setEffect(glow);
        Timeline glowAnim = new Timeline(
            new KeyFrame(Duration.ZERO, new KeyValue(glow.levelProperty(), 0.0)),
            new KeyFrame(Duration.seconds(1.5), new KeyValue(glow.levelProperty(), 0.9)),
            new KeyFrame(Duration.seconds(3.0), new KeyValue(glow.levelProperty(), 0.0))
        );
        glowAnim.setCycleCount(Animation.INDEFINITE);
        glowAnim.setAutoReverse(true);
        glowAnim.play();


        RotateTransition rot = new RotateTransition(Duration.seconds(4), imageView);
        rot.setByAngle(360);
        rot.setCycleCount(Animation.INDEFINITE);
        rot.setInterpolator(Interpolator.LINEAR);
        rot.play();


        ColorAdjust colorAdjust = new ColorAdjust();
        imageView.setEffect(colorAdjust); // NOTA: dacă avem două efecte, putem combina cu Blend; aici vom anima doar hue
        // Pentru a nu pierde Glow, compunem efectele: Glow peste ColorAdjust
        colorAdjust = new ColorAdjust();
        glow = new Glow(0.0);
        // combinem: aplicam glow ca efect copil al colorAdjust? Din JavaFX, un nod are UN singur effect; compunem folosind Inner effect chain:
        // colorAdjust -> glow
        colorAdjust.setInput(glow);
        imageView.setEffect(colorAdjust);

        Timeline hueAnim = new Timeline(
            new KeyFrame(Duration.ZERO, new KeyValue(colorAdjust.hueProperty(), -0.5)),
            new KeyFrame(Duration.seconds(3), new KeyValue(colorAdjust.hueProperty(), 0.5)),
            new KeyFrame(Duration.seconds(6), new KeyValue(colorAdjust.hueProperty(), -0.5))
        );
        hueAnim.setCycleCount(Animation.INDEFINITE);
        hueAnim.setAutoReverse(true);
        hueAnim.play();

        // Observație: glow-ul din colorAdjust.input este același glow — animăm glow tot cu hueAnim? Preferăm animare separată:
        Timeline glowAnim2 = new Timeline(
            new KeyFrame(Duration.ZERO, new KeyValue(((Glow)colorAdjust.getInput()).levelProperty(), 0.1)),
            new KeyFrame(Duration.seconds(2), new KeyValue(((Glow)colorAdjust.getInput()).levelProperty(), 2)),
            new KeyFrame(Duration.seconds(4), new KeyValue(((Glow)colorAdjust.getInput()).levelProperty(), 0.1))
        );
        glowAnim2.setCycleCount(Animation.INDEFINITE);
        glowAnim2.setAutoReverse(true);
        glowAnim2.play();

        // === 5) Butoane pentru comutare path și control viteza ===
        Button togglePathBtn = new Button("Comută Spirală / Cerc");
        togglePathBtn.setOnAction(e -> {
            usingSpiral = !usingSpiral;
            centerGroup.getChildren().clear();
            if (usingSpiral) {
                centerGroup.getChildren().addAll(path, imageView);
                pathTransition.stop();
                pathTransition.setPath(path);
                pathTransition.setDuration(Duration.seconds(10));
                pathTransition.play();
            } else {
                centerGroup.getChildren().addAll(circlePath, imageView);
                pathTransition.stop();
                pathTransition.setPath(circlePath);
                pathTransition.setDuration(Duration.seconds(8));
                pathTransition.play();
            }
        });

        Button speedUp = new Button("Faster");
        speedUp.setOnAction(e -> {
            // crește viteza
            // double newRate = pathTransition.getRate() + 0.5; 
            pathTransition.setRate(25);
            // System.out.println("Viteză actuală: " + newRate + "x");
        });

        Button slowDown = new Button("Slower");
        slowDown.setOnAction(e -> {
            // scade viteza dar nu o oprește
            // double newRate = Math.max(0.1, pathTransition.getRate() - 0.5); 
            pathTransition.setRate(1);
            // System.out.println("Viteză actuală: " + newRate + "x");
        });


        HBox controls = new HBox(10, togglePathBtn, speedUp, slowDown);
        controls.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setCenter(centerGroup);
        root.setBottom(controls);


        scene2 = new Scene(root, 400,600,Color.web("#0f1724"));
        


        pane2.getChildren().addAll(
            inapoi,
            imageView
        );
        
        
        
        
        




        

        

        
        
        
        
        
        
        
        
        
        
        Pane pane = new Pane();
        pane.getChildren().addAll(
            titlu,
            startBtn,stopBtn,
            path,
            path2,
            circle,
            circle2,
            changeScene
        );
        scene = new Scene(pane,400,600);


        titlu.setLayoutX(scene.getWidth() / 2 - 40);
        startBtn.setLayoutY(scene.getHeight() - 50);
        startBtn.setLayoutX(scene.getWidth()/3);

        stopBtn.setLayoutY(scene.getHeight() - 50);
        stopBtn.setLayoutX(scene.getWidth()/3 + scene.getWidth()/3);
        changeScene.setLayoutY(scene.getHeight() - 50);


        
        
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}