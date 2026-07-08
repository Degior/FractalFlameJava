package org.example.transformations;

import org.example.model.Point;

public class Swirl implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r2 = x * x + y * y;
        return new Point(
                x * Math.sin(r2) - y * Math.cos(r2),
                x * Math.cos(r2) + y * Math.sin(r2)
        );
    }
}
