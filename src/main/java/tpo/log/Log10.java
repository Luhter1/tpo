package src.main.java.tpo.log;

import src.main.java.tpo.func.FunctionRule;

public class Log10 implements FunctionRule {
    private final Ln ln;

    public Log10(Ln ln) {
        this.ln = ln;
    }

    public Log10() {
        this.ln = new Ln();
    }

    public double calculate(double x, double eps) {
        double numerator = this.ln.calculate(x, eps);
        double denominator = this.ln.calculate(10.0, eps);

        if (Double.isNaN(numerator) || Double.isNaN(denominator) || Math.abs(denominator) < eps) {
            return Double.NaN;
        }

        return numerator / denominator;
    }
}
