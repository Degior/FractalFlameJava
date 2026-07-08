package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Julia implements Transformation {
    private final Random random;

    public Julia() {
        this(new SecureRandom());
    }

    public Julia(Random random) {
        this.random = random;
    }

    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.sqrt(Math.hypot(x, y));
        double theta = Math.atan2(y, x) * 0.5;
        if (random.nextBoolean()) {
            theta += Math.PI;
        }
        return new Point(r * Math.cos(theta), r * Math.sin(theta));
    }
}
