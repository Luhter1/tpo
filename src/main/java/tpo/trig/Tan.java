package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Tan implements FunctionRule {
    private final Sin sin;
    private final Cos cos;

    public Tan(Sin sin, Cos cos) {
        this.sin = sin;
        this.cos = cos;
    }

    public Tan() {
        this.sin = new Sin();
        this.cos = new Cos();
    }

    public double calculate(double x, double eps) {
        double sin = this.sin.calculate(x, eps);
        double cos = this.cos.calculate(x, eps);

        if (Double.isNaN(sin) || Double.isNaN(cos) || Math.abs(cos) < eps) {
            return Double.NaN;
        }

        return sin / cos;
    }
}
