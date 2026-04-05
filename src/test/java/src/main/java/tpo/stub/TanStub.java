package src.main.java.tpo.stub;

import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Tan.
 *
 * Область допустимых значений: x in R \ {pi/2 + n*pi}.
 * Взаимозависимые точки: x = pi/2 + n*pi (cos = 0) -> NaN.
 */
public class TanStub extends Tan {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] xs = {
            0.0, -Math.PI, -2 * Math.PI,
            -0.1, -0.5, -1.0, -1.4,
            -1.8, -2.0, -2.5, -3.0,
            -3.3, -3.5, -4.0, -4.5,
            -5.0, -5.5, -6.0
        };
        for (double x : xs) {
            TABLE.put(x, Math.tan(x));
        }
        // Точки неопределённости (cos = 0)
        TABLE.put(-Math.PI / 2, Double.NaN);
        TABLE.put(-3 * Math.PI / 2, Double.NaN);
    }

    public TanStub(Sin sin, Cos cos) {
        super(sin, cos);
    }

    public TanStub() {
        super();
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
