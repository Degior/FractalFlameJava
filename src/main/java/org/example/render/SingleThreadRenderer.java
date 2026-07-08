package org.example.render;

import org.example.model.FractalImage;
import org.example.model.Pixel;
import org.example.model.Point;
import org.example.model.Rect;
import org.example.transformations.Transformation;

import java.security.SecureRandom;
import java.util.List;

public class SingleThreadRenderer implements Renderer {
    private static final double XMIN = -1.777;
    private static final double XMAX = 1.777;
    private static final double YMIN = -1.0;
    private static final double YMAX = 1.0;
    private static final int SKIPPED_STEPS = 20;

    private final int sampleCount;
    private final int stepsPerSample;
    private final FractalImage fractalImage;
    private final Rect rect;
    private final SecureRandom secureRandom;
    private final int symmetry;

    public SingleThreadRenderer(int sampleCount, int stepsPerSample, FractalImage fractalImage, SecureRandom secureRandom, int symmetry) {
        this.sampleCount = sampleCount;
        this.stepsPerSample = stepsPerSample;
        this.fractalImage = fractalImage;
        this.rect = new Rect(XMIN, YMIN, XMAX, YMAX);
        this.secureRandom = secureRandom;
        this.symmetry = Math.max(1, symmetry);
    }

    @Override
    public FractalImage render(List<Transformation> transformations, List<AffineTransformation> affineTransformations) {
        for (int num = 0; num < sampleCount; num++) {
            Point point = randomPoint();

            for (int step = -SKIPPED_STEPS; step < stepsPerSample; step++) {
                AffineTransformation affineTransformation = randomAffineTransformation(affineTransformations);
                Transformation transformation = randomTransformation(transformations);
                Point afterAffine = affineTransformation.apply(point);
                point = transformation.apply(afterAffine);

                if (step >= 0) {
                    drawSymmetricPoints(point, affineTransformation);
                }
            }
        }
        return fractalImage;
    }

    private Point randomPoint() {
        return new Point(
                secureRandom.nextDouble(XMIN, XMAX),
                secureRandom.nextDouble(YMIN, YMAX)
        );
    }

    private AffineTransformation randomAffineTransformation(List<AffineTransformation> affineTransformations) {
        int index = secureRandom.nextInt(affineTransformations.size());
        return affineTransformations.get(index);
    }

    private Transformation randomTransformation(List<Transformation> transformations) {
        int index = secureRandom.nextInt(transformations.size());
        return transformations.get(index);
    }

    private void drawSymmetricPoints(Point point, AffineTransformation affineTransformation) {
        double angleStep = 2.0 * Math.PI / symmetry;
        for (int i = 0; i < symmetry; i++) {
            Point rotatedPoint = rotate(point, angleStep * i);
            if (rect.contains(rotatedPoint)) {
                drawPoint(rotatedPoint, affineTransformation);
            }
        }
    }

    private Point rotate(Point point, double angle) {
        double sin = Math.sin(angle);
        double cos = Math.cos(angle);
        double x = point.x() * cos - point.y() * sin;
        double y = point.x() * sin + point.y() * cos;
        return new Point(x, y);
    }

    private void drawPoint(Point point, AffineTransformation affineTransformation) {
        int pixelX = (int) ((point.x() - XMIN) / (XMAX - XMIN) * fractalImage.getWidth());
        int pixelY = (int) ((YMAX - point.y()) / (YMAX - YMIN) * fractalImage.getHeight());

        if (!containsPixel(pixelX, pixelY)) {
            return;
        }

        Pixel pixel = fractalImage.getPixel(pixelX, pixelY);
        if (pixel.getHitCount() == 0) {
            pixel.setColor(affineTransformation.getRed(), affineTransformation.getGreen(), affineTransformation.getBlue());
        } else {
            pixel.mixColor(affineTransformation.getRed(), affineTransformation.getGreen(), affineTransformation.getBlue());
        }
        pixel.incrementHitCount();
    }

    private boolean containsPixel(int x, int y) {
        return x >= 0 && x < fractalImage.getWidth()
                && y >= 0 && y < fractalImage.getHeight();
    }

}
