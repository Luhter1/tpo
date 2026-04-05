package src.main.java.tpo.stub;

import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sin;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Cos.
 *
 * Область допустимых значений: x in (-infty, +infty).
 * Взаимозависимые точки: x = pi/2 + npi (cos = 0) — влияют на Tan, Sec, SystemFunction.
 */
public class CosStub extends Cos {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] xs = {
            // Взаимозависимые точки (cos = 0)
            -Math.PI / 2, -3 * Math.PI / 2,
            // Взаимозависимые точки (cos = +-1)
            0.0, -Math.PI, -2 * Math.PI,
            // Класс 1: (-pi/2, 0)
            -0.1, -0.5, -1.0, -1.4,
            // Класс 2: (-pi, -pi/2)
            -1.8, -2.0, -2.5, -3.0,
            // Класс 3: (-3pi/2, -pi)
            -3.3, -3.5, -4.0, -4.5,
            // Класс 4: (-2pi, -3pi/2)
            -5.0, -5.5, -6.0
        };
        for (double x : xs) {
            TABLE.put(x, Math.cos(x));
        }
    }

    public CosStub(Sin sin) {
        super(sin);
    }

    public CosStub() {
        super();
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
