package tpo;

public class Log10 {
    private static final double LN10 = Math.log(10);
    private final Ln ln;

    public Log10(Ln ln) {
        this.ln = ln;
    }

    public double calculate(double x, double eps) {
        return ln.calculate(x, eps) / LN10;
    }
}
