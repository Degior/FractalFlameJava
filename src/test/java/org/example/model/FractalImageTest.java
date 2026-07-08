package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FractalImageTest {
    @Test
    void constructorInitializesAllPixels() {
        FractalImage image = new FractalImage(3, 2);

        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                assertNotNull(image.getPixel(x, y));
            }
        }
    }

    @Test
    void mergeMergesMatchingPixels() {
        FractalImage target = new FractalImage(1, 1);
        FractalImage source = new FractalImage(1, 1);
        source.getPixel(0, 0).setColor(10, 20, 30);
        source.getPixel(0, 0).incrementHitCount();

        target.merge(source);

        assertEquals(10, target.getPixel(0, 0).getRed());
        assertEquals(20, target.getPixel(0, 0).getGreen());
        assertEquals(30, target.getPixel(0, 0).getBlue());
        assertEquals(1, target.getPixel(0, 0).getHitCount());
    }
}
