package lab10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main2 extends Application{

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("stage");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("doc2.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Evenimente");
        stage.setScene(scene);
        stage.setWidth(800);
        stage.setHeight(600);
        stage.setResizable(false);
        stage.show();
    }
    
}
