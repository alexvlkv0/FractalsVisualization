package com.fractals.fxapp;

import com.fractals.variants.Mandelbrot;
import com.fractals.variants.SierpinskiTriangle;
import javafx.event.ActionEvent;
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

    private String mode = "Mandelbrot";

    @FXML
    private void initialize() {
        canvas.widthProperty().bind(anchorPane.widthProperty());
        canvas.heightProperty().bind(anchorPane.heightProperty());

        canvas.widthProperty().addListener((obs, oldVal, newVal) -> redraw());
        canvas.heightProperty().addListener((obs, oldVal, newVal) -> redraw());

        setupMouseListeners();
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
    private final Mandelbrot mandelbrot = new Mandelbrot(100);
    private final SierpinskiTriangle sierpinskiTriangle = new SierpinskiTriangle();

    private void redraw() {
        switch (mode) {
            case "Mandelbrot" -> handleMandelbrotRendering();
            case "Sierpinski" -> handleSierpinskiTriangle();
        }
    }

    private void handleMandelbrotRendering() {
        int canvasWidth = (int) canvas.getWidth();
        int canvasHeight = (int) canvas.getHeight();
        if (canvasWidth <= 0 || canvasHeight <= 0) {
            return;
        }

        PixelWriter pw = canvas.getGraphicsContext2D().getPixelWriter();
        int maxIter = mandelbrot.getMaxIterations();

        for (int py = 0; py < canvasHeight; py++) {
            double wy = viewport.toWorldY(py, canvasHeight);

            for (int px = 0; px < canvasWidth; px++) {
                double wx = viewport.toWorldX(px, canvasWidth);

                int iter = mandelbrot.iterations(wx, wy);
                if (iter == maxIter) {
                    pw.setColor(px, py, Color.BLACK);
                } else {
                    double factor = (double) iter / maxIter;
                    pw.setColor(px, py, new Color(0.1 * factor, 0.8 * factor, 0.1 * factor, 1));
                }
            }
        }
    }

    private void handleSierpinskiTriangle() {
        int canvasWidth = (int) canvas.getWidth();
        int canvasHeight = (int) canvas.getHeight();
        if (canvasWidth <= 0 || canvasHeight <= 0) {
            return;
        }

        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, canvasWidth, canvasHeight);

        sierpinskiTriangle.draw(g, viewport, canvasWidth, canvasHeight);
    }

    @FXML
    public void onResetViewport(ActionEvent actionEvent) {
        viewport.reset();
        redraw();
    }

    @FXML
    public void onSelectMandelbrot(ActionEvent actionEvent) {
        mode = "Mandelbrot";
        redraw();
    }

    @FXML
    public void onSelectSierpinski(ActionEvent actionEvent) {
        mode = "Sierpinski";
        redraw();
    }
}
