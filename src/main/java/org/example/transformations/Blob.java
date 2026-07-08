package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Blob implements Transformation {
    private final double pa1;
    private final double pa2;
    private final double pa3;

    public Blob() {
        this(new SecureRandom());
    }

    public Blob(Random random) {
        this(random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0));
    }

    public Blob(double pa1, double pa2, double pa3) {
        this.pa1 = pa1;
        this.pa2 = pa2;
        this.pa3 = pa3;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y);
        double theta = Math.atan2(y, x);
        double factor = r * (pa2 + 0.5 * (pa1 - pa2) * (Math.sin(pa3 * theta) + 1.0));
        return new Point(factor * Math.cos(theta), factor * Math.sin(theta));
    }
}
