package org.example.render;

import org.example.model.Point;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AffineTransformationTest {
    private static final double EPS = 1e-9;

    @Test
    void applyTransformsPointUsingAffineCoefficients() {
        AffineTransformation transformation = new AffineTransformation(
                2.0, 3.0, 4.0,
                5.0, 6.0, 7.0,
                10, 20, 30
        );

        Point result = transformation.apply(new Point(1.0, 2.0));

        assertEquals(12.0, result.x(), EPS);
        assertEquals(24.0, result.y(), EPS);
    }

    @Test
    void storesColorComponents() {
        AffineTransformation transformation = new AffineTransformation(
                1.0, 0.0, 0.0,
                0.0, 1.0, 0.0,
                10, 20, 30
        );

        assertEquals(10, transformation.getRed());
        assertEquals(20, transformation.getGreen());
        assertEquals(30, transformation.getBlue());
    }
}
