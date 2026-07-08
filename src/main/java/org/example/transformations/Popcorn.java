package org.example.transformations;

import org.example.model.Point;

public class Popcorn implements Transformation {
    private final double c;
    private final double f;

    public Popcorn() {
        this(0.05, 0.05);
    }

    public Popcorn(double c, double f) {
        this.c = c;
        this.f = f;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        return new Point(
                x + c * Math.sin(Math.tan(3.0 * y)),
                y + f * Math.sin(Math.tan(3.0 * x))
        );
    }
}
