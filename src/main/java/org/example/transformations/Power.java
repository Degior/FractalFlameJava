package org.example.transformations;

import org.example.model.Point;

public class Power implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        double factor = Math.pow(r, Math.sin(theta));
        return new Point(factor * Math.cos(theta), factor * Math.sin(theta));
    }
}
