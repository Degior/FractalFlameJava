package org.example.transformations;

import org.example.model.Point;

public class Spherical implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r2 = x * x + y * y;
        if (r2 == 0.0) {
            return new Point(0.0, 0.0);
        }
        return new Point(x / r2, y / r2);
    }
}
