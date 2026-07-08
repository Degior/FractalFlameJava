package org.example.transformations;

import org.example.model.Point;

public class Collatz implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        return new Point(
                0.25 * (1.0 + 4.0 * x - (1.0 + 2.0 * x) * Math.cos(Math.PI * x)),
                0.25 * (1.0 + 4.0 * y - (1.0 + 2.0 * y) * Math.cos(Math.PI * y))
        );
    }
}
