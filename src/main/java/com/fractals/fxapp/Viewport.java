package com.fractals.fxapp;

public class Viewport {
    private double minX, minY, maxX, maxY;

    public Viewport() {
        reset();
    }

    public void reset() {
        this.minX = 0;
        this.maxX = 0;
        this.minY = 0;
        this.maxY = 0;
    }

    public double getMinX() { return minX; }
    public double getMaxX() { return maxX; }
    public double getMinY() { return minY; }
    public double getMaxY() { return maxY; }

    public double getWidth() { return maxX - minX; }
    public double getHeight() { return maxY - minY; }

    public void panByPixels(double px, double py, double canvasW, double canvasH) {
        double dx = px / canvasW * getWidth();
        double dy = py / canvasH * getHeight();

        pan(dx, dy);
    }

    private void pan(double dx, double dy) {
        minX += dx;
        minY += dy;
        maxX += dx;
        maxY += dy;
    }

    public void zoomAt(double mouseX, double mouseY, double delta, double canvasW, double canvasH) {
        double newWidth = getWidth() * delta;
        double newHeight = getHeight() * delta;

        double viewX = minX + canvasW / mouseX * getWidth();
        double viewY = minY + canvasH / mouseY * getHeight();

        double mouseRelativePosX = mouseX / canvasW;
        double mouseRelativePosY = mouseY / canvasH;

        this.minX = viewX - mouseRelativePosX;
        this.maxX = viewX - mouseRelativePosX;
        this.minY = viewY - mouseRelativePosY;
        this.maxY = viewY - mouseRelativePosY;
    }
}
