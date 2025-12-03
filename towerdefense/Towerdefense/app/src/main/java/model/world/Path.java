package model.world;

import util.Position;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Représente le chemin suivi par les ennemis.
 * On stocke des points de contrôle (polyline) et on génère
 * une liste de points interpolés pour un mouvement lissé (type spline simple).
 */
public class Path {

    private final List<Position> controlPoints;
    private final List<Position> interpolatedPoints;

    public Path(List<Position> controlPoints) {
        if (controlPoints == null || controlPoints.size() < 2) {
            throw new IllegalArgumentException("Path needs at least 2 control points");
        }
        this.controlPoints = List.copyOf(controlPoints);
        this.interpolatedPoints = generateInterpolatedPoints(this.controlPoints);
    }

    /** Points finaux utilisés pour le mouvement et le dessin */
    public List<Position> getPoints() {
        return Collections.unmodifiableList(interpolatedPoints);
    }

    /** Points de contrôle bruts */
    public List<Position> getControlPoints() {
        return Collections.unmodifiableList(controlPoints);
    }

    private List<Position> generateInterpolatedPoints(List<Position> cps) {
        List<Position> result = new ArrayList<>();
        int subdivisions = 15; // plus grand → plus lisse

        for (int i = 0; i < cps.size() - 1; i++) {
            Position p0 = cps.get(i);
            Position p1 = cps.get(i + 1);
            for (int step = 0; step < subdivisions; step++) {
                double t = (double) step / subdivisions;
                double x = p0.x() + t * (p1.x() - p0.x());
                double y = p0.y() + t * (p1.y() - p0.y());
                result.add(new Position(x, y));
            }
        }
        result.add(cps.get(cps.size() - 1));
        return result;
    }
}
