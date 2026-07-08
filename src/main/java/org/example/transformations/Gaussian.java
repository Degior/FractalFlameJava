package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Gaussian implements Transformation {
    private final Random random;

    public Gaussian() {
        this(new SecureRandom());
    }

    public Gaussian(Random random) {
        this.random = random;
    }

    @Override
    public Point apply(Point point) {
        double pa1 = random.nextDouble(-2.0, 2.0);
        double pa2 = random.nextDouble(-2.0, 2.0);
        double t = random.nextGaussian() * pa2 + pa1;
        double r = 2.0 * Math.PI * random.nextDouble();
        return new Point(t * Math.cos(r), t * Math.sin(r));
    }
}
