package tpo;

public class Ln {
    public double calculate(double x, double eps) {
        if (x <= 0) return Double.NaN;

        int k = 0;
        while (x > 2) { x /= 2; k++; }
        while (x < 0.5) { x *= 2; k--; }

        double t = (x - 1) / (x + 1);
        double t2 = t * t;
        double result = 0;
        double term = t;
        for (int n = 0; ; n++) {
            double contribution = term / (2 * n + 1);
            if (Math.abs(contribution) < eps) break;
            result += contribution;
            term *= t2;
        }

        return 2 * result + k * ln2(eps);
    }

    private double ln2(double eps) {
        double t = 1.0 / 3.0;
        double t2 = t * t;
        double result = 0;
        double term = t;
        for (int n = 0; ; n++) {
            double contribution = term / (2 * n + 1);
            if (Math.abs(contribution) < eps) break;
            result += contribution;
            term *= t2;
        }
        return 2 * result;
    }
}
