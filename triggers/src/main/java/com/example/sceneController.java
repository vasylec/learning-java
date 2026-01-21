package com.example;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class sceneController implements Initializable{


    @FXML
    TextField venit, cheltuieli;
    @SuppressWarnings("rawtypes")
    @FXML
    ComboBox theme;
    @FXML
    Label totalVenit, totalCheltuieli, economii;
    @FXML
    Button reset, add, istoric;
    @FXML
    ProgressBar nivelEconomii;


    @SuppressWarnings("unchecked")
    @Override
    public void initialize(URL arg0, ResourceBundle arg1){
        theme.getItems().add("Light");
        theme.getItems().add("Dark");

        theme.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return;

            Scene scene = theme.getScene(); 

            scene.getStylesheets().clear(); 

            if (newVal.equals("Light")) {
                scene.getStylesheets().add(
                    getClass().getResource("/light.css").toExternalForm()
                );
            } else {
                scene.getStylesheets().add(
                    getClass().getResource("/dark.css").toExternalForm()
                );
            }
        });

        totalVenit.setText("Total Venit: 0 Lei");
        totalCheltuieli.setText("Total Cheltuieli: 0 Lei");
        economii.setText("Economii: 0 Lei");


        reset.setOnAction(e -> {
            App.cheltuieli = 0;
            App.venit = 0;
            App.economii = 0;
            nivelEconomii.setProgress(0);

            totalVenit.setText("Total Venit: " + App.venit + " Lei");
            totalCheltuieli.setText("Total Cheltuieli: "+ App.cheltuieli +" Lei");
            economii.setText("Economii: "+ App.economii +" Lei");
        });


        venit.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.ENTER){
                add.fire();
            }
        });
        
        cheltuieli.setOnKeyPressed(e -> {
            if(e.getCode() == KeyCode.ENTER){
                add.fire();
            }
        });

        venit.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(!newVal){
                venit.clear();
            }
        });
        cheltuieli.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(!newVal){
                cheltuieli.clear();
            }
        });


        add.setVisible(false);
        add.setOnAction(e -> {
            double v = 0, c = 0;
            
            if(!venit.getText().isEmpty()){
                try {
                    v = Double.parseDouble(venit.getText());
                    
                } catch (Exception ex) {
                    v = 0;
                }
            }

            if(!cheltuieli.getText().isEmpty()){
                try {
                    c = Double.parseDouble(cheltuieli.getText());
                    
                } catch (Exception ex) {
                    c = 0;
                }
            }
        

            if(v != 0)
                App.listv.add(v);
            
            if(c != 0)
                App.listc.add(c);


            App.cheltuieli += c;
            App.venit += v;
            App.economii = App.venit - App.cheltuieli;

            totalVenit.setText("Total Venit: " + App.venit + " Lei");
            totalCheltuieli.setText("Total Cheltuieli: "+ App.cheltuieli +" Lei");
            economii.setText("Economii: "+ App.economii +" Lei");


            if(App.economii > 0){
                economii.setTextFill(Color.GREEN);
            }
            else{
                economii.setTextFill(Color.RED);
            }

            nivelEconomii.setProgress(App.economii / App.venit);
        });

        istoric.setOnAction(e -> {
            try {
                Stage stage = new Stage();
                Parent root = FXMLLoader.load(getClass().getResource("/istoric.fxml"));
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } catch (Exception ex) {
            }
            
            
        });
    }
    
}
