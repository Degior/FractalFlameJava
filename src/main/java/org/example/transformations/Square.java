package org.example.transformations;

import org.example.model.Point;

import java.security.SecureRandom;
import java.util.Random;

public class Square implements Transformation {
    private final Random random;

    public Square() {
        this(new SecureRandom());
    }

    public Square(Random random) {
        this.random = random;
    }

    @Override
    public Point apply(Point point) {
        return new Point(random.nextDouble() - 0.5, random.nextDouble() - 0.5);
    }
}
