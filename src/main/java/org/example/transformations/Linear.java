package org.example.transformations;

import org.example.model.Point;

public class Linear implements Transformation {
    @Override
    public Point apply(Point point) {
        return new Point(point.x(), point.y());
    }
}
