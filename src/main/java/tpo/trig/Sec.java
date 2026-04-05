package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Sec implements FunctionRule {
    private final Cos cos;

    public Sec(Cos cos) {
        this.cos = cos;
    }

    public Sec() {
        this.cos = new Cos();
    }

    public double calculate(double x, double eps) {
        double cos = this.cos.calculate(x, eps);

        if (Double.isNaN(cos) || Math.abs(cos) < eps) {
            return Double.NaN;
        }

        return 1.0 / cos;
    }
}
