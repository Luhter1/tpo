package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Cot implements FunctionRule {
    private final Sin sin;
    private final Cos cos;

    public Cot(Sin sin, Cos cos) {
        this.sin = sin;
        this.cos = cos;
    }

    public Cot() {
        this.sin = new Sin();
        this.cos = new Cos();
    }

    public double calculate(double x, double eps) {
        double sinVal = sin.calculate(x, eps);
        if (Math.abs(sinVal) < 1e-15) return Double.NaN;
        return cos.calculate(x, eps) / sinVal;
    }
}
