package com.example;

import com.example.model.LearningResource;
import com.example.service.ResourceLoader;

import javafx.application.Application;
import javafx.application.HostServices;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @SuppressWarnings("exports")
    public static Stage stage;
    public static String selectedFileType = "csv";   

    ObservableList<LearningResource> data;
    FilteredList<LearningResource> filteredData;

    public Main() {
        
    }

    @Override
    @SuppressWarnings("exports")
    public void start(Stage primaryStage) {
        stage = primaryStage;

        if (selectedFileType.equals("json")) {
            data = ResourceLoader.loadResourcesJSON();
        } else {
            data = ResourceLoader.loadResourcesCSV();
        }

        filteredData = new FilteredList<>(data, p -> true);

        TableView<LearningResource> table = new TableView<>(data);

        TableColumn<LearningResource, String> colTitle = new TableColumn<>("Title");
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<LearningResource, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));

        TableColumn<LearningResource, String> colLevel = new TableColumn<>("Level");
        colLevel.setCellValueFactory(new PropertyValueFactory<>("level"));

        table.getColumns().addAll(colTitle, colType, colLevel);

        // Icon column
        TableColumn<LearningResource, LearningResource> colIcon = new TableColumn<>("Icon");
        colIcon.setCellValueFactory(param -> new SimpleObjectProperty<>(param.getValue()));
        colIcon.setCellFactory(param -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(LearningResource item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    String type = item.getType().toLowerCase();
                    Image icon;

                    switch (type) {
                        case "video":
                            icon = new Image(getClass().getResourceAsStream("/img/video.png"));
                            break;
                        case "article":
                            icon = new Image(getClass().getResourceAsStream("/img/article.png"));
                            break;
                        case "course":
                            icon = new Image(getClass().getResourceAsStream("/img/course.png"));
                            break;
                        default:
                            icon = new Image(getClass().getResourceAsStream("/img/default.png"));
                    }

                    imageView.setImage(icon);
                    imageView.setFitHeight(20);
                    imageView.setPreserveRatio(true);

                    setGraphic(imageView);
                }
            }
        });

        table.getColumns().add(0, colIcon);

        // Detalii
        Label lblDetails = new Label("Select a resource to see details.");
        Hyperlink link = new Hyperlink("Open resource");
        link.setDisable(true);
        VBox detailBox = new VBox(5, lblDetails, link);

        // Logo
        Image logo = new Image(getClass().getResourceAsStream("/img/logo.jpg"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitHeight(50);
        logoView.setPreserveRatio(true);

        VBox topBox = new VBox(logoView);

        // Căutare + filtrare
        TextField textField = new TextField();
        textField.setPromptText("Căutare după titlu");
        Button button = new Button("Căutare");

        ComboBox<String> comboBox = new ComboBox<>();
        comboBox.setItems(FXCollections.observableArrayList("All", "Beginner", "Intermediate", "Advanced"));
        comboBox.getSelectionModel().selectFirst();

        Pane searchPane = new Pane(textField, button, comboBox);
        button.setLayoutX(300);
        comboBox.setLayoutX(150);

        HBox hbox = new HBox(topBox, searchPane);

        // Root
        BorderPane root = new BorderPane();
        root.setTop(hbox);
        root.setCenter(table);
        root.setRight(detailBox);

        Scene scene = new Scene(root, 800, 400);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Learning Resources");
        primaryStage.show();

        HostServices hostServices = getHostServices();

        // Select item
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                lblDetails.setText(
                        "Title: " + newSel.getTitle() + "\n" +
                        "Type: " + newSel.getType() + "\n" +
                        "Level: " + newSel.getLevel()
                );
                link.setText(newSel.getUrl());
                link.setDisable(false);

                link.setOnAction(e -> hostServices.showDocument(newSel.getUrl()));
            }
        });

        table.setItems(filteredData);

        button.setOnMouseClicked(e -> doSearch(textField, comboBox));
        textField.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                doSearch(textField, comboBox);
            }
        });
    }

    private void doSearch(TextField textField, ComboBox<String> comboBox) {
        String textVal = textField.getText().toLowerCase();
        String levelVal = comboBox.getValue();

        filteredData.setPredicate(item -> {
            boolean matchesText = textVal.isBlank() ||
                                  item.getTitle().toLowerCase().contains(textVal);

            boolean matchesLevel = levelVal.equals("All") ||
                                   item.getLevel().equals(levelVal);

            return matchesText && matchesLevel;
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
