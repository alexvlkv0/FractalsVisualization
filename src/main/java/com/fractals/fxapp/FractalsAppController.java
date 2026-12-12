package com.fractals.fxapp;

import com.fractals.Test;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class FractalsAppController {
    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;
    private double lastMouseX;
    private double lastMouseY;
    private final Viewport viewport =  new Viewport();

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> canvas.setWidth(newValue.doubleValue()));
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> canvas.setHeight(newValue.doubleValue()));

        setupMouseListeners();
        Test.drawRectangle(canvas.getGraphicsContext2D(), 400, 200, 100, 200, Color.DARKORANGE);
        redraw();
    }

    private void setupMouseListeners() {
        canvas.setOnMousePressed(event -> {
            lastMouseX = event.getX();
            lastMouseY = event.getY();
        });

        canvas.setOnMouseDragged(event -> {
            double dx = event.getX() - lastMouseX;
            double dy = event.getY() - lastMouseY;

            lastMouseX = event.getX();
            lastMouseY = event.getY();

            //TODO
            viewport.panByPixels(dx, dy, canvas.getWidth(), canvas.getHeight());
            redraw();
        });

        canvas.setOnScroll(event -> {
            double delta = event.getDeltaY() > 0 ? 0.8 : 1.2;
            viewport.zoomAt(event.getX(), event.getY(), delta, canvas.getWidth(), canvas.getHeight());
            redraw();
            //TODO
        });
    }

    private void redraw() {

    }
}
