package org.example.transformations;

import org.example.model.Point;

public class Tangent implements Transformation {
    @Override
    public Point apply(Point point) {
        return new Point(Math.sin(point.x()) / Math.cos(point.y()), Math.tan(point.y()));
    }
}
