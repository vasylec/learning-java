package lab10;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.layout.AnchorPane;

public class SarcinaController implements Initializable{

    @FXML
    private TextArea textArea;
    @FXML
    private AnchorPane pane;
    @FXML
    private MenuItem save,exit,delete;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        save.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCodeCombination.CONTROL_DOWN));
        save.setOnAction(_ -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("lab10/output.txt"))) {
                writer.write(textArea.getText());
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        delete.setAccelerator(new KeyCodeCombination(KeyCode.ESCAPE));

        delete.setOnAction(_ -> {
            textArea.setText("");
        });

        textArea.focusedProperty().addListener((_,_,new_val) ->{
            if(new_val){
                textArea.setStyle("-fx-control-inner-background: yellow");
            }
            else{
                textArea.setStyle("-fx-background-color: white");

            }
        });

        exit.setAccelerator(new KeyCodeCombination(KeyCode.E, KeyCodeCombination.CONTROL_DOWN));
        exit.setOnAction(_ ->{
            Sarcina.stage.close();
        });

    }
    
}
