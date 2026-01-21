package labFiguriG;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.ClosePath;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Main extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        stage.setWidth(800);stage.setHeight(600);
        stage.setTitle("Figuri geometrice");
        stage.show();
        Pane pane = new Pane();
        Scene scene = new Scene(pane);


        stage.setScene(scene);
        
        //CERC
        Circle circle = new Circle();
        circle.setRadius(50);
        circle.setFill(Color.RED);
        circle.setCenterX(400);
        circle.setCenterY(300);
        circle.setStroke(Color.BLACK);

        //RECTANGLE
        Rectangle rect = new Rectangle(50, 50, 100, 150);
        rect.setFill(Color.BLUE);
        rect.setStroke(Color.BLACK);

        //PATH

        Path cale = new Path();
        cale.getElements().add(new MoveTo(200, 200));
        cale.getElements().add(new LineTo(150, 50));
        cale.getElements().add(new LineTo(100, 150));
        cale.getElements().add(new ClosePath());
        cale.setStroke(Color.DARKGREEN);
        cale.setFill(Color.LIGHTGREEN);



        pane.getChildren().add(circle);
        pane.getChildren().add(rect);
        pane.getChildren().addAll(cale);    
    }
    
}
