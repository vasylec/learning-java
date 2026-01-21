module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;
    requires json.simple;

    opens com.example to javafx.fxml;
    opens com.example.model to javafx.base;
    exports com.example;
}
