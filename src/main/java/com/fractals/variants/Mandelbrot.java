package com.fractals.variants;

public final class Mandelbrot {
    private int maxIterations;

    public Mandelbrot(int maxIterations) {
        this.maxIterations = maxIterations;
    }

    public int iterations(double x0, double y0) {
        double xn = 0, yn = 0;

        int iter = 0;
        while (iter < maxIterations) {
            double xn2 = xn*xn,  yn2 = yn*yn;
            if (xn2 + yn2 > 4) break;

            double nextXn = xn2 - yn2 + x0;
            double nextYn = 2*xn*yn + y0;

            xn = nextXn;
            yn = nextYn;
            iter++;
        }
        return iter;
    }

    public int getMaxIterations() {
        return maxIterations;
    }
}
