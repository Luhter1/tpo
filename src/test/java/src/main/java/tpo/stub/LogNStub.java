package src.main.java.tpo.stub;

import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для LogN.
 *
 * Область допустимых значений: x in (0, +infty), base > 0, base != 1.
 * Взаимозависимые точки: x = 1 (log_n(1) = 0) -> NaN при делении в SystemFunction.
 */
public class LogNStub extends LogN {
    private final double stubBase;
    private static final Map<Double, Map<Double, Double>> TABLE = new HashMap<>();

    static {
        double[] bases = {2.0, 3.0, 10.0};
        double[] xs = {
            1.0,
            0.1, 0.3, 0.5, 0.7, 0.9, 0.99,
            1.01, 1.5, 2.0, 3.0, 5.0, 10.0
        };
        for (double base : bases) {
            Map<Double, Double> inner = new HashMap<>();
            for (double x : xs) {
                inner.put(x, Math.log(x) / Math.log(base));
            }
            TABLE.put(base, inner);
        }
    }

    public LogNStub(double base, Ln ln) {
        super(base, ln);
        this.stubBase = base;
    }

    public LogNStub(double base) {
        super(base);
        this.stubBase = base;
    }

    @Override
    public double calculate(double x, double eps) {
        Map<Double, Double> inner = TABLE.get(stubBase);
        if (inner == null) return Double.NaN;
        return inner.getOrDefault(x, Double.NaN);
    }
}
