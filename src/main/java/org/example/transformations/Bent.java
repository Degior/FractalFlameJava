package org.example.transformations;

import org.example.model.Point;

public class Bent implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        if (x < 0.0) {
            x *= 2.0;
        }
        if (y < 0.0) {
            y *= 0.5;
        }
        return new Point(x, y);
    }
}
