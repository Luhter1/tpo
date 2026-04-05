package src.main.java.tpo.trig;

import src.main.java.tpo.func.FunctionRule;

public class Cos implements FunctionRule {
    private final Sin sin;

    public Cos() {
        this.sin = new Sin();
    }

    public Cos(Sin sin) {
        this.sin = sin;
    }

    public double calculate(double x, double eps) {
        return sin.calculate(Math.PI / 2 - x, eps);
    }
}
