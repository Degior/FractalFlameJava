package org.example.transformations;

import org.example.model.Point;

public class Eyefish implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = 2.0 / (1.0 + Math.hypot(x, y));
        return new Point(r * x, r * y);
    }
}
