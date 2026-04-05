package src.main.java.tpo.log;

import src.main.java.tpo.func.FunctionRule;

public class LogN implements FunctionRule {
    private final Ln ln;
    private final double base;

    public LogN(double base, Ln ln) {
        this.base = base;
        this.ln = ln;
    }

    public LogN(double base) {
        this.base = base;
        this.ln = new Ln();
    }

    public double calculate(double x, double eps) {
        double numerator = this.ln.calculate(x, eps);
        double denominator = this.ln.calculate(this.base, eps);

        if (Double.isNaN(numerator) || Double.isNaN(denominator) || Math.abs(denominator) < eps) {
            return Double.NaN;
        }

        return numerator / denominator;
    }
}
