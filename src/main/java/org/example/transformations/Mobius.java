package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Mobius implements Transformation {
    private final double pa1;
    private final double pa2;
    private final double pa3;
    private final double pa4;

    public Mobius() {
        this(new SecureRandom());
    }

    public Mobius(Random random) {
        this(random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
                random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0));
    }

    public Mobius(double pa1, double pa2, double pa3, double pa4) {
        this.pa1 = pa1;
        this.pa2 = pa2;
        this.pa3 = pa3;
        this.pa4 = pa4;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double t = Math.pow(pa3 * x + pa4, 2.0) + pa3 * y * pa3 * y;
        if (t == 0.0) {
            return new Point(0.0, 0.0);
        }
        return new Point(
                ((pa1 * x + pa2) * (pa3 * x + pa4) + pa1 * pa3 * y * y) / t,
                (pa1 * y * (pa3 * x + pa4) - pa3 * y * (pa1 * x + pa2)) / t
        );
    }
}
