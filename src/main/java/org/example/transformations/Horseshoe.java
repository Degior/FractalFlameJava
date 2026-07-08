package org.example.transformations;

import org.example.model.Point;

public class Horseshoe implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        if (r == 0.0) {
            return new Point(0.0, 0.0);
        }
        return new Point((x - y) * (x + y) / r, 2.0 * x * y / r);
    }
}
