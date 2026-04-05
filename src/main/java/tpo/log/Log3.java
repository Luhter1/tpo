package src.main.java.tpo.log;

import src.main.java.tpo.func.FunctionRule;

public class Log3 implements FunctionRule {
    private final Ln ln;

    public Log3(Ln ln) {
        this.ln = ln;
    }

    public Log3() {
        this.ln = new Ln();
    }

    public double calculate(double x, double eps) {
        double numerator = this.ln.calculate(x, eps);
        double denominator = this.ln.calculate(3.0, eps);

        if (Double.isNaN(numerator) || Double.isNaN(denominator) || Math.abs(denominator) < eps) {
            return Double.NaN;
        }

        return numerator / denominator;
    }
}
