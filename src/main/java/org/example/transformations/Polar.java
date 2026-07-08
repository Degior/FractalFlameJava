package org.example.transformations;

import org.example.model.Point;

public class Polar implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        return new Point(Math.atan2(y, x) / Math.PI, Math.hypot(x, y) - 1.0);
    }
}
