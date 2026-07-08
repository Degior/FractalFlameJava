package org.example.transformations;

import org.example.model.Point;

public class Spiral implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        if (r == 0.0) {
            return new Point(0.0, 0.0);
        }
        double theta = Math.atan2(y, x);
        return new Point(
                (Math.cos(theta) + Math.sin(r)) / r,
                (Math.sin(theta) - Math.cos(r)) / r
        );
    }
}
