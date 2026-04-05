package tpo;

public class Sin {
    public double calculate(double x, double eps) {
        double twoPi = 2 * Math.PI;
        x = x - twoPi * Math.floor((x + Math.PI) / twoPi);

        double result = 0;
        double term = x;
        for (int n = 1; Math.abs(term) >= eps; n++) {
            result += term;
            term *= -x * x / ((2.0 * n) * (2.0 * n + 1));
        }
        return result;
    }
}
