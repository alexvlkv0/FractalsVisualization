module com.fractals.fxapp {
        requires javafx.controls;
        requires javafx.fxml;

        opens com.fractals.fxapp to javafx.fxml, javafx.graphics;
        exports com.fractals.fxapp;
}