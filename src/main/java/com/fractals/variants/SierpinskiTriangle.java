package com.fractals.variants;

import com.fractals.fxapp.Viewport;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Треугольник Серпинского через рекурсию с адаптивной глубиной.
 *
 * <p>Делим треугольник, пока он виден на экране крупнее {@link #MIN_PIXELS}
 * пикселей; треугольники целиком за пределами канвы отбрасываем. Благодаря
 * этому глубина рекурсии растёт вместе с зумом, а число обрабатываемых
 * треугольников остаётся примерно постоянным — зум можно делать сколь угодно
 * глубоким (до предела точности {@code double}).
 */
public class SierpinskiTriangle {

    private static final double SIDE = 8.0;

    private static final double MIN_PIXELS = 1.5;

    private static final int MAX_DEPTH = 60;

    public void draw(GraphicsContext g, Viewport viewport, double canvasWidth, double canvasHeight) {
        g.setFill(Color.BLACK);

        double circumradius = SIDE / Math.sqrt(3);
        double inradius = SIDE / (2 * Math.sqrt(3));

        draw(g, viewport, canvasWidth, canvasHeight,
                0, -circumradius,
                -SIDE / 2, inradius,
                SIDE / 2, inradius,
                0);
    }

    private void draw(GraphicsContext g, Viewport viewport,
                      double canvasWidth, double canvasHeight,
                      double x1, double y1,
                      double x2, double y2,
                      double x3, double y3,
                      int depth) {
        double p1x = viewport.toPixelX(x1, canvasWidth), p1y = viewport.toPixelY(y1, canvasHeight);
        double p2x = viewport.toPixelX(x2, canvasWidth), p2y = viewport.toPixelY(y2, canvasHeight);
        double p3x = viewport.toPixelX(x3, canvasWidth), p3y = viewport.toPixelY(y3, canvasHeight);

        double minX = Math.min(p1x, Math.min(p2x, p3x));
        double maxX = Math.max(p1x, Math.max(p2x, p3x));
        double minY = Math.min(p1y, Math.min(p2y, p3y));
        double maxY = Math.max(p1y, Math.max(p2y, p3y));

        if (maxX < 0 || minX > canvasWidth || maxY < 0 || minY > canvasHeight) {
            return;
        }

        if (depth >= MAX_DEPTH || Math.max(maxX - minX, maxY - minY) <= MIN_PIXELS) {
            g.fillPolygon(new double[]{p1x, p2x, p3x}, new double[]{p1y, p2y, p3y}, 3);
            return;
        }

        double m12x = (x1 + x2) / 2, m12y = (y1 + y2) / 2;
        double m23x = (x2 + x3) / 2, m23y = (y2 + y3) / 2;
        double m31x = (x3 + x1) / 2, m31y = (y3 + y1) / 2;

        draw(g, viewport, canvasWidth, canvasHeight, x1, y1, m12x, m12y, m31x, m31y, depth + 1);
        draw(g, viewport, canvasWidth, canvasHeight, m12x, m12y, x2, y2, m23x, m23y, depth + 1);
        draw(g, viewport, canvasWidth, canvasHeight, m31x, m31y, m23x, m23y, x3, y3, depth + 1);
    }
}
