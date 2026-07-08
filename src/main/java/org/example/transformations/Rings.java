package org.example.transformations;

import org.example.model.Point;

public class Rings implements Transformation {
    private final double c;

    public Rings() {
        this(0.5);
    }

    public Rings(double c) {
        this.c = c;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        double c2 = c * c;
        double prefix = ((r + c2) % (2.0 * c2)) - c2 + r * (1.0 - c2);
        return new Point(prefix * Math.cos(theta), prefix * Math.sin(theta));
    }
}
