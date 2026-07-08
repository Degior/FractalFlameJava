package org.example.transformations;

import org.example.model.Point;

public class Cosine implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        return new Point(
                Math.cos(Math.PI * x) * Math.cosh(y),
                -Math.sin(Math.PI * x) * Math.sinh(y)
        );
    }
}
