module com.fractals.fxapp {
        requires javafx.controls;
        requires javafx.fxml;


        opens com.fractals.fxapp to javafx.fxml;
        exports com.fractals.fxapp;
        }