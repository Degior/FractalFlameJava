package org.example.app;

import org.example.image.ImageUtils;
import org.example.model.FractalImage;
import org.example.render.AffineTransformation;
import org.example.render.AffineTransformationFactory;
import org.example.render.MultiThreadRenderer;
import org.example.render.Renderer;
import org.example.transformations.Heart;
import org.example.transformations.Swirl;
import org.example.transformations.Transformation;

import java.io.IOException;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        int width = 1200;
        int height = 800;
        int sampleCount = 100_000;
        int stepsPerSample = 1000;
        int threadCount = 4;
        int symmetry = 3;

        SecureRandom random = new SecureRandom();
        List<AffineTransformation> affineTransformations = AffineTransformationFactory.createRandom(8, random);
        List<Transformation> transformations = List.of(new Heart(), new Swirl());

        Renderer renderer = new MultiThreadRenderer(sampleCount, stepsPerSample, threadCount, width, height, symmetry);

        long start = System.nanoTime();
        FractalImage renderedImage = renderer.render(transformations, affineTransformations);
        long finish = System.nanoTime();

        Path outputPath = Path.of("fractal-flame.png");
        ImageUtils.savePng(renderedImage, outputPath, 2.2);

        System.out.println("Saved image: " + outputPath.toAbsolutePath());
        System.out.println("Threads: " + threadCount);
        System.out.printf("Elapsed time: %.3f seconds%n", (finish - start) / 1_000_000_000.0);
    }
}
