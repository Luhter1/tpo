package tpo;

public class Sec {
    private final Cos cos;

    public Sec(Cos cos) {
        this.cos = cos;
    }

    public double calculate(double x, double eps) {
        double cosVal = cos.calculate(x, eps);
        if (Math.abs(cosVal) < 1e-15) return Double.NaN;
        return 1.0 / cosVal;
    }
}
