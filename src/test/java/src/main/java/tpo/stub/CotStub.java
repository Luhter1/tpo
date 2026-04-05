package src.main.java.tpo.stub;

import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Sin;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Cot.
 *
 * Область допустимых значений: x in R \ {npi}.
 * Взаимозависимые точки: x = npi (sin = 0) -> NaN.
 */
public class CotStub extends Cot {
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
            TABLE.put(x, Math.cos(x) / Math.sin(x));
        }
        // Точки неопределённости (sin = 0)
        TABLE.put(0.0, Double.NaN);
        TABLE.put(-Math.PI, Double.NaN);
        TABLE.put(-2 * Math.PI, Double.NaN);
    }

    public CotStub(Sin sin, Cos cos) {
        super(sin, cos);
    }

    public CotStub() {
        super();
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
