package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RectTest {
    @Test
    void containsPointInsideBounds() {
        Rect rect = new Rect(-1.0, -2.0, 3.0, 4.0);

        assertTrue(rect.contains(new Point(0.0, 0.0)));
    }

    @Test
    void containsBoundaryPoints() {
        Rect rect = new Rect(-1.0, -2.0, 3.0, 4.0);

        assertTrue(rect.contains(new Point(-1.0, -2.0)));
        assertTrue(rect.contains(new Point(3.0, 4.0)));
    }

    @Test
    void rejectsPointOutsideBounds() {
        Rect rect = new Rect(-1.0, -2.0, 3.0, 4.0);

        assertFalse(rect.contains(new Point(3.1, 0.0)));
        assertFalse(rect.contains(new Point(0.0, 4.1)));
    }
}
