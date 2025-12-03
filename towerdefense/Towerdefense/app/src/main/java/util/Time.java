package util;

public class Time {

    public static double clampDelta(double delta) {
        if (delta > 0.05) {
            return 0.05;
        }
        return Math.max(delta, 0.0);
    }
}
