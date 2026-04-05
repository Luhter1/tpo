package tpo;

public class Log3 {
    private static final double LN3 = Math.log(3);
    private final Ln ln;

    public Log3(Ln ln) {
        this.ln = ln;
    }

    public double calculate(double x, double eps) {
        return ln.calculate(x, eps) / LN3;
    }
}
