package org.example.render;

import org.example.model.FractalImage;
import org.example.transformations.Transformation;

import java.security.SecureRandom;
import java.util.List;

public class MultiThreadRenderer implements Renderer {
    private final int sampleCount;
    private final int stepsPerSample;
    private final int threadCount;
    private final int width;
    private final int height;
    private final int symmetry;

    public MultiThreadRenderer(int sampleCount, int stepsPerSample, int threadCount, int width, int height, int symmetry) {
        this.sampleCount = sampleCount;
        this.stepsPerSample = stepsPerSample;
        this.threadCount = threadCount;
        this.width = width;
        this.height = height;
        this.symmetry = Math.max(1, symmetry);
    }

    @Override
    public FractalImage render(List<Transformation> transformations, List<AffineTransformation> affineTransformations) {
        int samplesPerThread = sampleCount / threadCount;
        int remainder = sampleCount % threadCount;

        FractalImage[] results = new FractalImage[threadCount];

        Thread[] tasks = new Thread[threadCount];
        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;
            final int localSampleCount = samplesPerThread + (i < remainder ? 1 : 0);

            tasks[i] = new Thread(() -> {
                FractalImage localImage = new FractalImage(width, height);
                SingleThreadRenderer renderer = new SingleThreadRenderer(
                        localSampleCount,
                        stepsPerSample,
                        localImage,
                        new SecureRandom(),
                        symmetry
                );

                results[threadIndex] = renderer.render(transformations, affineTransformations);
            });

            tasks[i].start();
        }
        try {
            for (Thread task : tasks) task.join();
        } catch (InterruptedException ex) {
            System.out.println(ex.getMessage());
        }

        FractalImage result = new FractalImage(width, height);

        for (FractalImage localResult : results) {
            if (localResult != null) {
                result.merge(localResult);
            }
        }

        return result;
    }
}
