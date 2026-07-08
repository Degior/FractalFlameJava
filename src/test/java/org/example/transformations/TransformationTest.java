package org.example.transformations;

import org.example.model.Point;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransformationTest {
    private static final double EPS = 1e-9;

    @Test
    void linearReturnsSamePoint() {
        Point result = new Linear().apply(new Point(2.5, -3.0));

        assertPointEquals(new Point(2.5, -3.0), result);
    }

    @Test
    void sinusoidalAppliesSinToBothCoordinates() {
        Point result = new Sinusoidal().apply(new Point(0.0, Math.PI / 2.0));

        assertPointEquals(new Point(0.0, 1.0), result);
    }

    @Test
    void sphericalDividesBySquaredRadius() {
        Point result = new Spherical().apply(new Point(2.0, 0.0));

        assertPointEquals(new Point(0.5, 0.0), result);
    }

    @Test
    void sphericalHandlesZeroRadius() {
        Point result = new Spherical().apply(new Point(0.0, 0.0));

        assertPointEquals(new Point(0.0, 0.0), result);
    }

    @Test
    void swirlUsesSquaredRadius() {
        Point source = new Point(1.0, 2.0);
        double r2 = source.x() * source.x() + source.y() * source.y();

        Point result = new Swirl().apply(source);

        assertPointEquals(
                new Point(
                        source.x() * Math.sin(r2) - source.y() * Math.cos(r2),
                        source.x() * Math.cos(r2) + source.y() * Math.sin(r2)
                ),
                result
        );
    }

    @Test
    void heartUsesCurrentProjectOrientation() {
        Point result = new Heart().apply(new Point(1.0, 0.0));

        assertPointEquals(new Point(0.0, 1.0), result);
    }

    @Test
    void horseshoeUsesRadius() {
        Point result = new Horseshoe().apply(new Point(3.0, 4.0));

        assertPointEquals(new Point(-1.4, 4.8), result);
    }

    @Test
    void polarConvertsToAngleAndRadius() {
        Point result = new Polar().apply(new Point(0.0, 1.0));

        assertPointEquals(new Point(0.5, 0.0), result);
    }

    @Test
    void handkerchiefUsesThetaAndRadius() {
        Point source = new Point(1.0, 2.0);
        double r = Math.hypot(source.x(), source.y());
        double theta = Math.atan2(source.y(), source.x());

        Point result = new Handkerchief().apply(source);

        assertPointEquals(new Point(r * Math.sin(theta + r), r * Math.cos(theta - r)), result);
    }

    @Test
    void diskUsesPiScaledRadiusAndAngle() {
        Point result = new Disk().apply(new Point(0.0, 1.0));

        assertPointEquals(new Point(0.0, -0.5), result);
    }

    @Test
    void spiralHandlesZeroRadius() {
        Point result = new Spiral().apply(new Point(0.0, 0.0));

        assertPointEquals(new Point(0.0, 0.0), result);
    }

    @Test
    void hyperbolicUsesThetaAndRadius() {
        Point result = new Hyperbolic().apply(new Point(1.0, 0.0));

        assertPointEquals(new Point(0.0, 1.0), result);
    }

    @Test
    void diamondUsesThetaAndRadius() {
        Point result = new Diamond().apply(new Point(1.0, 0.0));

        assertPointEquals(new Point(0.0, Math.sin(1.0)), result);
    }

    @Test
    void exUsesCubedSineAndCosine() {
        Point source = new Point(1.0, 1.0);
        double r = Math.hypot(source.x(), source.y());
        double theta = Math.atan2(source.y(), source.x());
        double i = Math.pow(Math.sin(theta + r), 3.0);
        double j = Math.pow(Math.cos(theta - r), 3.0);

        Point result = new Ex().apply(source);

        assertPointEquals(new Point(r * (i + j), r * (i - j)), result);
    }

    @Test
    void bentScalesNegativeCoordinates() {
        Point result = new Bent().apply(new Point(-2.0, -4.0));

        assertPointEquals(new Point(-4.0, -2.0), result);
    }

    @Test
    void wavesUsesConfiguredParameters() {
        Point result = new Waves(2.0, 4.0, 3.0, 5.0).apply(new Point(1.0, 2.0));

        assertPointEquals(
                new Point(1.0 + 2.0 * Math.sin(2.0 / 16.0), 2.0 + 3.0 * Math.sin(1.0 / 25.0)),
                result
        );
    }

    @Test
    void fisheyeSwapsCoordinatesWithScale() {
        Point result = new Fisheye().apply(new Point(3.0, 4.0));

        assertPointEquals(new Point(8.0 / 6.0, 6.0 / 6.0), result);
    }

    @Test
    void popcornUsesConfiguredParameters() {
        Point result = new Popcorn(0.2, 0.3).apply(new Point(0.1, 0.2));

        assertPointEquals(
                new Point(0.1 + 0.2 * Math.sin(Math.tan(0.6)), 0.2 + 0.3 * Math.sin(Math.tan(0.3))),
                result
        );
    }

    @Test
    void exponentialUsesExpAndPi() {
        Point result = new Exponential().apply(new Point(1.0, 0.5));

        assertPointEquals(new Point(0.0, 1.0), result);
    }

    @Test
    void powerUsesRadiusRaisedToSineTheta() {
        Point result = new Power().apply(new Point(1.0, 0.0));

        assertPointEquals(new Point(1.0, 0.0), result);
    }

    @Test
    void cosineUsesHyperbolicFunctions() {
        Point result = new Cosine().apply(new Point(0.0, 1.0));

        assertPointEquals(new Point(Math.cosh(1.0), 0.0), result);
    }

    @Test
    void ringsUsesConfiguredParameter() {
        Point result = new Rings(0.5).apply(new Point(1.0, 0.0));
        double c2 = 0.25;
        double prefix = ((1.0 + c2) % (2.0 * c2)) - c2 + 1.0 * (1.0 - c2);

        assertPointEquals(new Point(prefix, 0.0), result);
    }

    @Test
    void fanUsesConfiguredParameter() {
        Point result = new Fan(0.5).apply(new Point(1.0, 0.0));
        double t = Math.PI * 0.5 * 0.5 / 2.0;

        assertPointEquals(new Point(Math.cos(t), Math.sin(t)), result);
    }

    @Test
    void eyefishScalesCoordinates() {
        Point result = new Eyefish().apply(new Point(3.0, 4.0));

        assertPointEquals(new Point(1.0, 8.0 / 6.0), result);
    }

    @Test
    void bubbleUsesFourPlusSquaredRadius() {
        Point result = new Bubble().apply(new Point(1.0, 2.0));

        assertPointEquals(new Point(4.0 / 9.0, 8.0 / 9.0), result);
    }

    @Test
    void cylinderKeepsYAndSinesX() {
        Point result = new Cylinder().apply(new Point(Math.PI / 2.0, 3.0));

        assertPointEquals(new Point(1.0, 3.0), result);
    }

    @Test
    void tangentUsesSinOverCosAndTan() {
        Point result = new Tangent().apply(new Point(Math.PI / 2.0, 0.0));

        assertPointEquals(new Point(1.0, 0.0), result);
    }

    @Test
    void crossHandlesSingularity() {
        Point result = new Cross().apply(new Point(1.0, 1.0));

        assertPointEquals(new Point(0.0, 0.0), result);
    }

    @Test
    void collatzUsesCoordinateFormula() {
        Point result = new Collatz().apply(new Point(1.0, 2.0));

        assertPointEquals(new Point(2.0, 1.0), result);
    }

    @Test
    void mobiusUsesConfiguredParameters() {
        Point result = new Mobius(1.0, 2.0, 3.0, 4.0).apply(new Point(0.5, 0.25));
        double t = Math.pow(3.0 * 0.5 + 4.0, 2.0) + 3.0 * 0.25 * 3.0 * 0.25;

        assertPointEquals(
                new Point(
                        ((1.0 * 0.5 + 2.0) * (3.0 * 0.5 + 4.0) + 1.0 * 3.0 * 0.25 * 0.25) / t,
                        (1.0 * 0.25 * (3.0 * 0.5 + 4.0) - 3.0 * 0.25 * (1.0 * 0.5 + 2.0)) / t
                ),
                result
        );
    }

    @Test
    void blobUsesConfiguredParameters() {
        Point result = new Blob(1.0, 0.5, 2.0).apply(new Point(1.0, 0.0));
        double factor = 1.0 * (0.5 + 0.5 * (1.0 - 0.5) * (Math.sin(0.0) + 1.0));

        assertPointEquals(new Point(factor, 0.0), result);
    }

    @Test
    void notBrokenWavesMatchesWaves() {
        Point source = new Point(1.0, 2.0);

        assertPointEquals(
                new Waves(2.0, 4.0, 3.0, 5.0).apply(source),
                new NotBrokenWaves(2.0, 4.0, 3.0, 5.0).apply(source)
        );
    }

    @Test
    void curlUsesConfiguredParameters() {
        Point result = new Curl(0.5, 0.25).apply(new Point(1.0, 2.0));
        double t1 = 1.0 + 0.5 * 1.0 + 0.25 * (1.0 - 4.0);
        double t2 = 0.5 * 2.0 + 2.0 * 0.25 * 1.0 * 2.0;
        double denominator = t1 * t1 + t2 * t2;

        assertPointEquals(new Point((1.0 * t1 + 2.0 * t2) / denominator, (2.0 * t1 - 1.0 * t2) / denominator), result);
    }

    @Test
    void randomTransformationsReturnFiniteValues() {
        Transformation[] transformations = {
                new Julia(), new Noise(), new Blur(), new Square(), new Gaussian()
        };

        for (Transformation transformation : transformations) {
            Point result = transformation.apply(new Point(0.25, -0.5));
            assertFinite(result);
        }
    }

    @Test
    void squareReturnsPointInsideHalfUnitSquare() {
        Point result = new Square(new java.util.Random(1)).apply(new Point(10.0, 20.0));

        assertEquals(true, result.x() >= -0.5 && result.x() < 0.5);
        assertEquals(true, result.y() >= -0.5 && result.y() < 0.5);
    }

    private static void assertPointEquals(Point expected, Point actual) {
        assertEquals(expected.x(), actual.x(), EPS);
        assertEquals(expected.y(), actual.y(), EPS);
    }

    private static void assertFinite(Point point) {
        assertEquals(true, Double.isFinite(point.x()));
        assertEquals(true, Double.isFinite(point.y()));
    }
}
