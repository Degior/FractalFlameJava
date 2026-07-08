package org.example.transformations;

import org.example.model.Point;

public class Cylinder implements Transformation {
    @Override
    public Point apply(Point point) {
        return new Point(Math.sin(point.x()), point.y());
    }
}
