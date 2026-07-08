package org.example.transformations;

import org.example.model.Point;

public class Exponential implements Transformation {
    @Override
    public Point apply(Point point) {
        double factor = Math.exp(point.x() - 1.0);
        return new Point(
                factor * Math.cos(Math.PI * point.y()),
                factor * Math.sin(Math.PI * point.y())
        );
    }
}
