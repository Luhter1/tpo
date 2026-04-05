package src.main.java.tpo.stub;

import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sec;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Sec.
 *
 * Область допустимых значений: x in R \ {pi/2 + npi}.
 * Взаимозависимые точки: x = pi/2 + npi (cos = 0) -> NaN.
 */
public class SecStub extends Sec {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] normal = {
            0.0, -Math.PI, -2 * Math.PI,
            -0.1, -0.5, -1.0, -1.4,
            -1.8, -2.0, -2.5, -3.0,
            -3.3, -3.5, -4.0, -4.5,
            -5.0, -5.5, -6.0
        };
        for (double x : normal) {
            double cosVal = Math.cos(x);
            TABLE.put(x, 1.0 / cosVal);
        }
        // Точки неопределённости (cos = 0)
        TABLE.put(-Math.PI / 2, Double.NaN);
        TABLE.put(-3 * Math.PI / 2, Double.NaN);
    }

    public SecStub(Cos cos) {
        super(cos);
    }

    public SecStub() {
        super();
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
