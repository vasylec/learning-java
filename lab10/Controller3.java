
//Sarcina c + d

package lab10;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.AnchorPane;




public class Controller3 implements Initializable{

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private MenuItem save, open, exit;

    

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        
        for (javafx.scene.Node node : anchorPane.getChildren()) {
            if (node instanceof TextField) {
                TextField textField = (TextField) node;


                textField.focusedProperty().addListener((_, _, newv) -> {
                    if(newv){
                        textField.setStyle("-fx-border-color: blue");
                    }
                    else{
                        textField.setStyle("-fx-border-color: lightgray");
                    }
                });
            }
        }


        Platform.runLater(() -> anchorPane.requestFocus());

        save.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN));
        save.setOnAction(_ -> {
            System.out.println("FISIER SALVAT");
        });

        open.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.CONTROL_DOWN));
        open.setOnAction(_ ->{
            System.out.println("FISIER DESCHIS");
        });

        
        exit.setAccelerator(new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN));
        exit.setOnAction(_ ->{
            
            Main3.stage.close();
        });

        
    }
    
}
