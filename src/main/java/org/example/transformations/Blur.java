package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Blur implements Transformation {
    private final Random random;

    public Blur() {
        this(new SecureRandom());
    }

    public Blur(Random random) {
        this.random = random;
    }

    @Override
    public Point apply(Point point) {
        double theta = random.nextDouble();
        double r = random.nextDouble();
        return new Point(theta * Math.cos(2.0 * Math.PI * r), theta * Math.sin(2.0 * Math.PI * r));
    }
}
