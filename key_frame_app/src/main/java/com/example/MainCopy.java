package com.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Aplicatie single-file JavaFX: toate cerintele in clasa Main
 * - Deseneaza forme de baza pe Canvas
 * - Deseneaza curbe Bézier si linii punctate
 * - Ofera Slider-e pentru Rotate, Scale, Translate
 * - Animatie Timeline: elipsa care oscileaza, viteza controlabila
 * - Integreaza transformari (rotate/scale/translate) in timpul animatiei
 */
public class MainCopy extends Application {

    private double time = 0; // timp intern folosit pentru animatie

    @SuppressWarnings("exports")
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Sarcini JavaFX - Totul in clasa Main");

        final int W = 900;
        final int H = 650;

        Canvas canvas = new Canvas(W, H);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Sliders pentru transformari
        Slider rotateSlider = new Slider(-360, 360, 0);
        rotateSlider.setPrefWidth(220);
        Slider scaleSlider = new Slider(0.1, 3.0, 1.0);
        scaleSlider.setPrefWidth(220);
        Slider translateXSlider = new Slider(-300, 300, 0);
        translateXSlider.setPrefWidth(220);
        Slider translateYSlider = new Slider(-300, 300, 0);
        translateYSlider.setPrefWidth(220);
        Slider speedSlider = new Slider(0.0, 3.0, 1.0); // controleaza viteza animatiei
        speedSlider.setPrefWidth(220);

        // Labels
        Label rotateLabel = new Label("Rotate: 0°");
        Label scaleLabel = new Label("Scale: 1.00");
        Label translateXLabel = new Label("Translate X: 0");
        Label translateYLabel = new Label("Translate Y: 0");
        Label speedLabel = new Label("Viteza: 1.00x");

        // Ascultatori pentru update instant
        rotateSlider.valueProperty().addListener((obs, oldV, newV) -> {
            rotateLabel.setText(String.format("Rotate: %.1f°", newV.doubleValue()));
            draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
        });
        scaleSlider.valueProperty().addListener((obs, oldV, newV) -> {
            scaleLabel.setText(String.format("Scale: %.2f", newV.doubleValue()));
            draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
        });
        translateXSlider.valueProperty().addListener((obs, oldV, newV) -> {
            translateXLabel.setText(String.format("Translate X: %.0f", newV.doubleValue()));
            draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
        });
        translateYSlider.valueProperty().addListener((obs, oldV, newV) -> {
            translateYLabel.setText(String.format("Translate Y: %.0f", newV.doubleValue()));
            draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
        });
        speedSlider.valueProperty().addListener((obs, oldV, newV) -> {
            speedLabel.setText(String.format("Viteza: %.2fx", newV.doubleValue()));
        });

        // Layout control
        VBox controls = new VBox(8);
        controls.setPadding(new Insets(10));

        HBox rBox = new HBox(8, rotateLabel, rotateSlider);
        HBox sBox = new HBox(8, scaleLabel, scaleSlider);
        HBox txBox = new HBox(8, translateXLabel, translateXSlider);
        HBox tyBox = new HBox(8, translateYLabel, translateYSlider);
        HBox vBox = new HBox(8, speedLabel, speedSlider);

        controls.getChildren().addAll(
                new Label("Transformari si Viteza:"),
                rBox,
                sBox,
                txBox,
                tyBox,
                new Separator(),
                vBox
        );

        BorderPane root = new BorderPane();
        root.setCenter(canvas);
        root.setRight(controls);

        Scene scene = new Scene(root, W + 300, H);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Timeline: actualizeaza animatia la ~60 FPS
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(16), e -> {
            // Incrementeaza timpul in functie de sliderul de viteza
            double dt = 0.016; // aprox 16ms
            time += dt * speedSlider.getValue();
            draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        // Desen initial
        draw(gc, W, H, rotateSlider.getValue(), scaleSlider.getValue(), translateXSlider.getValue(), translateYSlider.getValue(), time);
    }

    /**
     * Functie principala care deseneaza totul pe canvas.
     * Parametrii transformare + time (pentru animatie)
     */
    private void draw(GraphicsContext gc, int W, int H, double rotateDeg, double scale, double tx, double ty, double time) {
        gc.setFill(Color.web("#ffffff"));
        gc.fillRect(0, 0, W, H);

        // --- Sarcina 1: Figuri geometrice de baza ---
        // Dreptunghi umplut
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(30, 30, 180, 120);
        gc.setStroke(Color.DARKBLUE);
        gc.setLineWidth(2);
        gc.strokeRect(30, 30, 180, 120);

        // Cerc
        gc.setFill(Color.PEACHPUFF);
        gc.fillOval(250, 40, 120, 120);
        gc.setStroke(Color.ORANGE);
        gc.setLineWidth(2);
        gc.strokeOval(250, 40, 120, 120);

        // Arc
        gc.setStroke(Color.FORESTGREEN);
        gc.setLineWidth(5);
        gc.strokeArc(400, 30, 140, 120, 45, 220, ArcType.OPEN);

        // Triunghi (poligon)
        double[] xPoints = {600, 540, 700};
        double[] yPoints = {160, 260, 260};
        gc.setFill(Color.LIGHTYELLOW);
        gc.fillPolygon(xPoints, yPoints, 3);
        gc.setStroke(Color.GOLDENROD);
        gc.setLineWidth(3);
        gc.strokePolygon(xPoints, yPoints, 3);

        // --- Sarcina 2: Căi și curbe personalizate (Bézier) ---
        gc.setLineWidth(3);
        gc.setStroke(Color.MEDIUMPURPLE);
        gc.setLineDashes(12, 8); // linie punctata
        gc.beginPath();
        gc.moveTo(80, 320);
        gc.bezierCurveTo(200, 220, 320, 420, 450, 330);
        gc.stroke();
        gc.setLineDashes(0); // reset dashes

        // Un alt exemplu de curba cu umplere
        gc.setFill(Color.rgb(220, 200, 255, 0.35));
        gc.beginPath();
        gc.moveTo(80, 380);
        gc.bezierCurveTo(190, 300, 320, 500, 460, 420);
        gc.lineTo(460, 500);
        gc.lineTo(80, 500);
        gc.closePath();
        gc.fill();
        gc.setStroke(Color.PURPLE);
        gc.setLineWidth(2);
        gc.stroke();

        // --- Sarcina 3-5: Transformari si animatie integrata ---
        // Vom desena o elipsa animata care oscileaza pe axa x, iar transformari (rotate/scale/translate)
        // sunt aplicate simultan.

        double centerX = W / 2.0;
        double centerY = H / 2.0 + 60;

        // Oscilatie: folosim sinus pentru miscare "oscilanta"
        double oscillationRadius = 200;
        double oscillationX = Math.sin(time * 2.0) * oscillationRadius; // frecventa relativa
        double oscillationY = Math.cos(time * 1.3) * 30; // un mic efect vertical

        // Salvam contextul
        gc.save();

        // Aplicam translate catre centrul la care vrem sa lucram + user translate
        gc.translate(centerX + tx, centerY + ty);

        // Aplicam rotatie (convertim grade in radiale intern) - rotate pega de centru curent
        gc.rotate(rotateDeg + time * 20.0); // adaugam o rotatie dependenta de timp pentru dinamica

        // Aplicam scalare
        gc.scale(scale, scale);

        // Desenam axele locale (pentru vizualizare transformari)
        gc.setLineWidth(1);
        gc.setStroke(Color.rgb(0,0,0,0.15));
        gc.strokeLine(-400, 0, 400, 0); // axa X
        gc.strokeLine(0, -300, 0, 300); // axa Y

        // Desenam elipsa animata folosind offset-ul oscilant — acesta este influentat de transformari deja aplicate
        double ellipseW = 140;
        double ellipseH = 80;
        gc.setFill(Color.rgb(255, 120, 80, 0.85));
        gc.fillOval(oscillationX - ellipseW/2.0, oscillationY - ellipseH/2.0, ellipseW, ellipseH);
        gc.setStroke(Color.DARKRED);
        gc.setLineWidth(2);
        gc.strokeOval(oscillationX - ellipseW/2.0, oscillationY - ellipseH/2.0, ellipseW, ellipseH);

        // Cateva elemente suplimentare care beneficiaza de aceleasi transformari
        gc.setFill(Color.rgb(255,255,255,0.9));
        gc.fillText("Elipsa animata", -30, -ellipseH/2.0 - 10);

        // Restauram contextul pentru a nu altera desenele urmatoare
        gc.restore();

        // Draw legend si instructiuni
        gc.setFill(Color.BLACK);
        gc.fillText("Legenda:", 30, 320);
        gc.fillText("- Forme de baza: dreput, cerc, arc, triunghi (Sarcina 1)", 30, 340);
        gc.fillText("- Curbe Bézier si linii punctate (Sarcina 2)", 30, 360);
        gc.fillText("- Transformari: Rotate/Scale/Translate controlate prin Slider (Sarcina 3)", 30, 380);
        gc.fillText("- Animatie: elipsa care oscileaza; viteza controlata (Sarcina 4)", 30, 400);
        gc.fillText("- Transformari aplicate in timpul animatiei (Sarcina 5)", 30, 420);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
