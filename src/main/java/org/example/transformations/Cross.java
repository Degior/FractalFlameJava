package org.example.transformations;

import org.example.model.Point;

public class Cross implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double denominator = x * x - y * y;
        if (denominator == 0.0) {
            return new Point(0.0, 0.0);
        }
        double r = 1.0 / Math.abs(denominator);
        return new Point(x * r, y * r);
    }
}
