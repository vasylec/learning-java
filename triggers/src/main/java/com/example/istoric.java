package com.example;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

public class istoric implements Initializable{

    @FXML
    @SuppressWarnings("rawtypes")
    ListView lvc, lvv;

    @Override
    @SuppressWarnings("unchecked")
    public void initialize(URL arg0, ResourceBundle arg1) {
        ObservableList<Double> lc = FXCollections.observableArrayList(App.listc);
        ObservableList<Double> lv = FXCollections.observableArrayList(App.listv);


        lvc.setItems(lv);
        lvv.setItems(lc);
        
        
        
        
    }
    
}
