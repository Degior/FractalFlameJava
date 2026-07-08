package org.example.transformations;

import org.example.model.Point;

public class Heart implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.sqrt(x * x + y * y);
        double angle = r * Math.atan2(y, x);
        return new Point(r * Math.sin(angle), r * Math.cos(angle));
    }
}
