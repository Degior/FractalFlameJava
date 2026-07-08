package org.example.transformations;

import org.example.model.Point;

public class Disk implements Transformation {
    @Override
    public Point apply(Point point) {
        double x = point.x();
        double y = point.y();
        double r = Math.hypot(x, y) * Math.PI;
        double theta = Math.atan2(y, x) / Math.PI;
        return new Point(theta * Math.sin(r), theta * Math.cos(r));
    }
}
