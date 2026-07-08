package org.example.transformations;

import org.example.model.Point;

public class Waves implements Transformation {
    private final double b;
    private final double c;
    private final double e;
    private final double f;

    public Waves() {
        this(0.5, 1.0, 0.5, 1.0);
    }

    public Waves(double b, double c, double e, double f) {
        this.b = b;
        this.c = c;
        this.e = e;
        this.f = f;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        return new Point(
                x + b * Math.sin(y / (c * c)),
                y + e * Math.sin(x / (f * f))
        );
    }
}
