package org.example.render;

import org.example.model.Point;

public class AffineTransformation {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;
    private final int red;
    private final int green;
    private final int blue;

    public AffineTransformation(double a, double b, double c, double d, double e, double f, int red, int green, int blue) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public Point apply(Point point) {
        double x = a * point.x() + b * point.y() + c;
        double y = d * point.x() + e * point.y() + f;
        return new Point(x, y);
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }
}
