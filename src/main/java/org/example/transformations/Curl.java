package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Curl implements Transformation {
    private final double pa1;
    private final double pa2;

    public Curl() {
        this(new SecureRandom());
    }

    public Curl(Random random) {
        this(random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0));
    }

    public Curl(double pa1, double pa2) {
        this.pa1 = pa1;
        this.pa2 = pa2;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double t1 = 1.0 + pa1 * x + pa2 * (x * x - y * y);
        double t2 = pa1 * y + 2.0 * pa2 * x * y;
        double denominator = t1 * t1 + t2 * t2;
        if (denominator == 0.0) {
            return new Point(0.0, 0.0);
        }
        return new Point((x * t1 + y * t2) / denominator, (y * t1 - x * t2) / denominator);
    }
}
