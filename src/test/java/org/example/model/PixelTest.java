package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PixelTest {
    @Test
    void mixColorAveragesCurrentAndNewColor() {
        Pixel pixel = new Pixel(100, 80, 60, new Point(0.0, 0.0));

        pixel.mixColor(200, 40, 20);

        assertEquals(150, pixel.getRed());
        assertEquals(60, pixel.getGreen());
        assertEquals(40, pixel.getBlue());
    }

    @Test
    void mergeCopiesNonEmptyPixelIntoEmptyPixel() {
        Pixel target = new Pixel(0, 0, 0, new Point(0.0, 0.0));
        Pixel source = new Pixel(100, 150, 200, new Point(0.0, 0.0));
        source.incrementHitCount();
        source.incrementHitCount();

        target.merge(source);

        assertEquals(100, target.getRed());
        assertEquals(150, target.getGreen());
        assertEquals(200, target.getBlue());
        assertEquals(2, target.getHitCount());
    }

    @Test
    void mergeUsesHitCountWeightedColorAverage() {
        Pixel target = new Pixel(100, 0, 0, new Point(0.0, 0.0));
        target.incrementHitCount();
        Pixel source = new Pixel(200, 0, 0, new Point(0.0, 0.0));
        source.incrementHitCount();
        source.incrementHitCount();
        source.incrementHitCount();

        target.merge(source);

        assertEquals(175, target.getRed());
        assertEquals(4, target.getHitCount());
    }
}
