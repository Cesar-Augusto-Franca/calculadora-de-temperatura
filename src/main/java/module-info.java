module com.example.calculadorea {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculadorea to javafx.fxml;
    exports com.example.calculadorea;
}