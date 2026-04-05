package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Csc implements FunctionRule {
    private final Sin sin;

    public Csc(Sin sin) {
        this.sin = sin;
    }

    public Csc() {
        this.sin = new Sin();
    }

    public double calculate(double x, double eps) {
        double sin = this.sin.calculate(x, eps);

        if (Double.isNaN(sin) || Math.abs(sin) < eps) {
            return Double.NaN;
        }

        return 1.0 / sin;
    }
}
