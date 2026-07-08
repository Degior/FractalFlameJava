package org.example.transformations;

import org.example.model.Point;

public class Diamond implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        return new Point(Math.sin(theta) * Math.cos(r), Math.cos(theta) * Math.sin(r));
    }
}
