package org.example.model;

public final class Pixel {
    private int red;
    private int green;
    private int blue;
    private int hitCount;
    private final Point point;

    public Pixel(int red, int green, int blue, Point point) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.hitCount = 0;
        this.point = point;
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

    public int getHitCount() {
        return hitCount;
    }

    public Point getPoint() {
        return point;
    }

    public void setColor(int red, int green, int blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    public void mixColor(int red, int green, int blue) {
        this.red = (this.red + red) / 2;
        this.green = (this.green + green) / 2;
        this.blue = (this.blue + blue) / 2;
    }

    public void incrementHitCount() {
        hitCount++;
    }

    public void merge(Pixel other) {
        if (other.getHitCount() == 0) {
            return;
        }

        if (this.hitCount == 0) {
            this.red = other.red;
            this.green = other.green;
            this.blue = other.blue;
            this.hitCount = other.hitCount;
            return;
        }

        int totalHitCount = this.hitCount + other.hitCount;

        this.red = (this.red * this.hitCount + other.red * other.hitCount) / totalHitCount;
        this.green = (this.green * this.hitCount + other.green * other.hitCount) / totalHitCount;
        this.blue = (this.blue * this.hitCount + other.blue * other.hitCount) / totalHitCount;
        this.hitCount = totalHitCount;
    }
}
