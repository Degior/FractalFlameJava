package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Noise implements Transformation {
    private final Random random;

    public Noise() {
        this(new SecureRandom());
    }

    public Noise(Random random) {
        this.random = random;
    }

    @Override
    public Point apply(Point point) {
        double theta = random.nextDouble();
        double r = random.nextDouble();
        return new Point(
                theta * point.x() * Math.cos(2.0 * Math.PI * r),
                theta * point.y() * Math.sin(2.0 * Math.PI * r)
        );
    }
}
