module com.example {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.base;

    opens com.example to javafx.graphics;
    exports com.example;
}
