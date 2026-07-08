package org.example.image;

import org.example.model.FractalImage;
import org.example.model.Pixel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;

public final class ImageUtils {
    private ImageUtils() {
    }

    public static void savePng(FractalImage image, Path path) throws IOException {
        savePng(image, path, 2.2);
    }

    public static void savePng(FractalImage image, Path path, double gamma) throws IOException {
        BufferedImage bufferedImage = toBufferedImage(image, gamma);
        ImageIO.write(bufferedImage, "png", path.toFile());
    }

    public static BufferedImage toBufferedImage(FractalImage image, double gamma) {
        BufferedImage bufferedImage = new BufferedImage(
                image.getWidth(),
                image.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );

        int maxHitCount = findMaxHitCount(image);
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                Pixel pixel = image.getPixel(x, y);
                int rgb = toRgb(pixel, maxHitCount, gamma);
                bufferedImage.setRGB(x, y, rgb);
            }
        }

        return bufferedImage;
    }

    private static int findMaxHitCount(FractalImage image) {
        int maxHitCount = 0;
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                maxHitCount = Math.max(maxHitCount, image.getPixel(x, y).getHitCount());
            }
        }
        return maxHitCount;
    }

    private static int toRgb(Pixel pixel, int maxHitCount, double gamma) {
        if (pixel.getHitCount() == 0 || maxHitCount == 0) {
            return 0;
        }

        double normal = Math.log10(pixel.getHitCount()) / Math.log10(maxHitCount);
        double brightness = Math.pow(normal, 1.0 / gamma);
        int red = clamp((int) (pixel.getRed() * brightness));
        int green = clamp((int) (pixel.getGreen() * brightness));
        int blue = clamp((int) (pixel.getBlue() * brightness));

        return red << 16 | green << 8 | blue;
    }

    private static int clamp(int value) {
        return Math.max(0, Math.min(255, value));
    }
}
