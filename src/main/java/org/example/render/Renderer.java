package org.example.render;

import org.example.model.FractalImage;
import org.example.transformations.Transformation;

import java.util.List;

public interface Renderer {
    FractalImage render(List<Transformation> transformations, List<AffineTransformation> affineTransformations);
}
