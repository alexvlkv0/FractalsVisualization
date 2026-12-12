package com.fractals.fxapp;

public class Viewport {
    private double minX, minY, maxX, maxY;

    public Viewport() {
        reset();
    }

    public void reset() {
        this.minX = -5;
        this.maxX = 5;
        this.minY = -5;
        this.maxY = 5;
    }

    public double getMinX() { return minX; }
    public double getMaxX() { return maxX; }
    public double getMinY() { return minY; }
    public double getMaxY() { return maxY; }

    public double getWidth() { return maxX - minX; }
    public double getHeight() { return maxY - minY; }

    // Пиксель X -> мировая координата X
    public double toWorldX(double pixelX, double canvasWidth) {
        return minX + (pixelX / canvasWidth) * getWidth();
    }

    // Пиксель Y -> мировая координата Y
    public double toWorldY(double pixelY, double canvasHeight) {
        return minY + (pixelY / canvasHeight) * getHeight();
    }

    public double toPixelX(double worldX, double canvasW) {
        return ((worldX - minX) / (maxX - minX)) * canvasW;
    }

    public double toPixelY(double worldY, double canvasH) {
        return ((worldY - minY) / (maxY - minY)) * canvasH;
    }

    public void panByPixels(double px, double py, double canvasW, double canvasH) {
        double dx = px / canvasW * getWidth();
        double dy = py / canvasH * getHeight();

        pan(dx, dy);
    }

    private void pan(double dx, double dy) {
        minX -= dx;
        minY -= dy;
        maxX -= dx;
        maxY -= dy;
    }

    public void zoomAt(double mouseX, double mouseY, double delta, double canvasW, double canvasH) {
        double viewX = toWorldX(mouseX, canvasW);
        double viewY = toWorldY(mouseY, canvasH);

        double newW = (maxX - minX) * delta;
        double newH = (maxY - minY) * delta;

        double mouseRelativePosX = mouseX / canvasW;
        double mouseRelativePosY = mouseY / canvasH;

        this.minX = viewX - mouseRelativePosX * newW;
        this.maxX = this.minX + newW;

        this.minY = viewY - mouseRelativePosY * newH;
        this.maxY = this.minY + newH;
    }
}
