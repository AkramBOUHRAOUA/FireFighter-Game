package util;

public class Position {

    private final double x;
    private final double y;

    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Utilisé dans MovementService : target.x(), current.x(), etc.
    public double x() {
        return x;
    }

    public double y() {
        return y;
    }

    // Utile pour le ciblage : on renvoie la distance AU CARRÉ
    public double distanceTo(Position other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return dx * dx + dy * dy;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Position))
            return false;
        Position other = (Position) obj;
        return Double.compare(x, other.x) == 0 &&
                Double.compare(y, other.y) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Position(" + x + ", " + y + ")";
    }
}
