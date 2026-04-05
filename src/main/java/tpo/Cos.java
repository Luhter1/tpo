package tpo;

public class Cos {
    private final Sin sin;

    public Cos(Sin sin) {
        this.sin = sin;
    }

    public double calculate(double x, double eps) {
        return sin.calculate(Math.PI / 2 - x, eps);
    }
}
