module com.example.javafxtemperature {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxtemperature to javafx.fxml;
    exports com.example.javafxtemperature;
}