package src.main.java.tpo.log;

import src.main.java.tpo.func.FunctionRule;

public class Ln implements FunctionRule {
    private static final int MAX_ITERATIONS = 100_000;
    
    public double calculate(double x, double eps) {
        if (Double.isNaN(x) || Double.isInfinite(x) || x <= 0 || eps <= 0) {
            return Double.NaN;
        }

        double t = (x - 1.0) / (x + 1.0);
        double term = t;
        double sum = 0.0;
        int n = 0;

        while (Math.abs(term) / (2 * n + 1) > eps) {
            sum += term / (2 * n + 1);
            term *= t * t;
            n++;

            if (n > MAX_ITERATIONS) {
                break;
            }
        }

        return 2.0 * sum;
    }
}
