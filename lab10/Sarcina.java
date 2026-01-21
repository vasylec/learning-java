// Sarcină practică complexă: Realizați o mini-aplicație: - 
// Afișează textul introdus de utilizator într-un TextArea - 
// Textul este resetat când se apasă ESC - Are un buton care 
// salvează (simulat) textul apăsând Ctrl+S - TextArea devine 
// galben când este în focus

package lab10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Sarcina extends Application{

    public static Stage stage;

    @Override
    public void start(Stage stage) throws Exception {
        Sarcina.stage = stage;
        stage.setTitle("stage");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("sarcina.fxml"));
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