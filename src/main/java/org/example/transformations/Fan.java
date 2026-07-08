package org.example.transformations;

import org.example.model.Point;

public class Fan implements Transformation {
    private final double c;

    public Fan() {
        this(0.5);
    }

    public Fan(double c) {
        this.c = c;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        double t = Math.PI * c * c / 2.0;
        double angle = theta % (t * 2.0) > t ? theta - t : theta + t;
        return new Point(r * Math.cos(angle), r * Math.sin(angle));
    }
}
