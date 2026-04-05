package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Sin implements FunctionRule {
    private static final int MAX_ITERATIONS = 100_000;

    public double calculate(double x, double eps) {
        if (Double.isNaN(x) || Double.isInfinite(x) || eps <= 0) {
            return Double.NaN;
        }

        double normalized = normalize(x);

        double term = normalized;
        double sum = normalized;
        int n = 1;

        while (Math.abs(term) > eps) {
            term *= -normalized * normalized / ((2.0 * n) * (2.0 * n + 1.0));
            sum += term;
            n++;

            if (n > MAX_ITERATIONS) {
                break;
            }
        }

        return sum;
    }

    private double normalize(double x) {
        double twoPi = 2.0 * Math.PI;
        x %= twoPi;
        if (x > Math.PI) {
            x -= twoPi;
        } else if (x < -Math.PI) {
            x += twoPi;
        }
        return x;
    }
}
