package src.main.java.tpo.log;

import src.main.java.tpo.func.FunctionRule;

public class Log2 implements FunctionRule {
    private final Ln ln;

    public Log2(Ln ln) {
        this.ln = ln;
    }

    public Log2() {
        this.ln = new Ln();
    }

    public double calculate(double x, double eps) {
        double numerator = this.ln.calculate(x, eps);
        double denominator = this.ln.calculate(2.0, eps);

        if (Double.isNaN(numerator) || Double.isNaN(denominator) || Math.abs(denominator) < eps) {
            return Double.NaN;
        }

        return numerator / denominator;
    }
}
