public class MathUtil {

    public static double distance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double[] normalize(double x, double y) {
        double len = Math.sqrt(x * x + y * y);
        if (len == 0) return new double[]{0.0, 0.0};
        return new double[]{x / len, y / len};
    }

    public static double clamp(double val, double min, double max) {
        if (val < min) return min;
        if (val > max) return max;
        return val;
    }

    public static double mapRange(double value, double a, double b, double c, double d) {
        if (b - a == 0) return c;
        double t = (value - a) / (b - a);
        return c + t * (d - c);
    }

    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    public static double randRange(java.util.Random rnd, double min, double max) {
        return min + rnd.nextDouble() * (max - min);
    }
}
