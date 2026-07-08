package org.example.model;

public class FractalImage {
    private final Pixel[][] pixels;
    private final int width;
    private final int height;

    public FractalImage(int width, int height) {
        this.width = width;
        this.height = height;
        this.pixels = new Pixel[width][height];
        initializePixels();
    }

    private void initializePixels() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                pixels[x][y] = new Pixel(0, 0, 0, new Point(x, y));
            }
        }
    }

    public Pixel[][] getPixels() {
        return pixels;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Pixel getPixel(int x, int y) {
        return pixels[x][y];
    }

    public void merge(FractalImage other) {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                pixels[x][y].merge(other.pixels[x][y]);
            }
        }
    }
}
