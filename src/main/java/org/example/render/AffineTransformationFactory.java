package org.example.render;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public final class AffineTransformationFactory {
    private AffineTransformationFactory() {
    }

    public static List<AffineTransformation> createRandom(int count, SecureRandom random) {
        List<AffineTransformation> transformations = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            transformations.add(createRandom(random));
        }
        return transformations;
    }

    public static List<AffineTransformation> createDefault() {
        return List.of(
                new AffineTransformation(0.5, 0.0, -0.5, 0.0, 0.5, 0.0, 255, 80, 80),
                new AffineTransformation(0.5, 0.0, 0.5, 0.0, 0.5, 0.0, 80, 255, 120),
                new AffineTransformation(0.5, -0.3, 0.0, 0.3, 0.5, 0.4, 80, 160, 255)
        );
    }

    private static AffineTransformation createRandom(SecureRandom random) {
        double a = random.nextDouble(-1.0, 1.0);
        double b = random.nextDouble(-1.0, 1.0);
        double c = random.nextDouble(-1.0, 1.0);
        double d = random.nextDouble(-1.0, 1.0);
        double e = random.nextDouble(-1.0, 1.0);
        double f = random.nextDouble(-1.0, 1.0);

        int red = random.nextInt(256);
        int green = random.nextInt(256);
        int blue = random.nextInt(256);

        return new AffineTransformation(a, b, c, d, e, f, red, green, blue);
    }
}
