package org.example.transformations;

import org.example.model.Point;

public class Bubble implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = 4.0 + x * x + y * y;
        return new Point(4.0 * x / r, 4.0 * y / r);
    }
}
