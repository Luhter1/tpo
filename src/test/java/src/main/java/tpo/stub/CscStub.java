package src.main.java.tpo.stub;

import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sin;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Csc.
 *
 * Область допустимых значений: x in R \ {npi}.
 * Взаимозависимые точки: x = npi (sin = 0) -> NaN.
 */
public class CscStub extends Csc {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] normal = {
            -0.1, -0.5, -1.0, -1.4,
            -1.8, -2.0, -2.5, -3.0,
            -3.3, -3.5, -4.0, -4.5,
            -5.0, -5.5, -6.0,
            -Math.PI / 2, -3 * Math.PI / 2
        };
        for (double x : normal) {
            double sinVal = Math.sin(x);
            TABLE.put(x, 1.0 / sinVal);
        }
        // Точки неопределённости (sin = 0)
        TABLE.put(0.0, Double.NaN);
        TABLE.put(-Math.PI, Double.NaN);
        TABLE.put(-2 * Math.PI, Double.NaN);
    }

    public CscStub(Sin sin) {
        super(sin);
    }

    public CscStub() {
        super();
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
