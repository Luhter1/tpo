package tpo;

public class Log2 {
    private static final double LN2 = Math.log(2);
    private final Ln ln;

    public Log2(Ln ln) {
        this.ln = ln;
    }

    public double calculate(double x, double eps) {
        return ln.calculate(x, eps) / LN2;
    }
}
