package lab10;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;



public class Controller implements Initializable{

    @FXML
    private Label label1, label2;

    @FXML
    private AnchorPane pane;

    private int k = 0;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        
        label2.setText("Total taste apasate: "+k);
        
        Platform.runLater(() -> pane.requestFocus());
        pane.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {

                label1.setText("Tasta apasata: "+event.getCode());
                k++;
                label2.setText("Total taste apasate: "+k);

            }
            
        });

    }
    
}
