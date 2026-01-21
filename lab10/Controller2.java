package lab10;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseButton;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;



public class Controller2 implements Initializable{

    @FXML
    private Circle circle1, circle2, circle3;


    @FXML
    private void enter(){
        circle1.setFill(Color.RED);
        circle2.setFill(Color.RED);
        circle3.setFill(Color.RED);
    }
    @FXML
    private void exit(){
        circle1.setFill(Color.DODGERBLUE);
        circle2.setFill(Color.DODGERBLUE);
        circle3.setFill(Color.DODGERBLUE);

    }

    

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        
        circle1.setOnMouseClicked(event -> {
            if(event.getButton() == MouseButton.SECONDARY){
                circle1.setFill(Color.YELLOW);
                circle1.setRadius(65);
            }
            else if(event.getButton() == MouseButton.PRIMARY){
                circle1.setFill(Color.GREEN);
                circle1.setRadius(80);
            }
        });
        circle2.setOnMouseClicked(event -> {
            if(event.getButton() == MouseButton.SECONDARY){
                circle2.setFill(Color.YELLOW);
                circle2.setRadius(65);
            }
            else if(event.getButton() == MouseButton.PRIMARY){
                circle2.setFill(Color.GREEN);
                circle2.setRadius(80);
            }
        });
        circle3.setOnMouseClicked(event -> {
            if(event.getButton() == MouseButton.SECONDARY){
                circle3.setFill(Color.YELLOW);
                circle3.setRadius(65);
            }
            else if(event.getButton() == MouseButton.PRIMARY){
                circle3.setFill(Color.GREEN);
                circle3.setRadius(80);
            }
        });
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        circle1.setOnMouseEntered(new EventHandler<Event>() {
            @Override
            public void handle(Event arg0) {
                circle1.setFill(Color.RED);
            }
        });
        circle1.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event arg0) {
                circle1.setFill(Color.DODGERBLUE);
            }
            
        });
        circle2.setOnMouseEntered(new EventHandler<Event>() {
            @Override
            public void handle(Event arg0) {
                circle2.setFill(Color.RED);
            }
        });
        circle2.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event arg0) {
                circle2.setFill(Color.DODGERBLUE);
            }
            
        });
        circle3.setOnMouseEntered(new EventHandler<Event>() {
            @Override
            public void handle(Event arg0) {
                circle3.setFill(Color.RED);
            }
        });
        circle3.setOnMouseExited(new EventHandler<Event>() {

            @Override
            public void handle(Event arg0) {
                circle3.setFill(Color.DODGERBLUE);
            }
            
        });
        

    }
    
}
