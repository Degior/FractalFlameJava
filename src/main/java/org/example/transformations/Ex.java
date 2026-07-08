package org.example.transformations;

import org.example.model.Point;

public class Ex implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        double i = Math.pow(Math.sin(theta + r), 3.0);
        double j = Math.pow(Math.cos(theta - r), 3.0);
        return new Point(r * (i + j), r * (i - j));
    }
}
