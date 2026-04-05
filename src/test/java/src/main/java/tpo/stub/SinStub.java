package src.main.java.tpo.stub;

import src.main.java.tpo.func.FunctionRule;
import src.main.java.tpo.trig.Sin;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Sin.
 *
 * Область допустимых значений: x in (-infty, +infty) — все действительные числа.
 * Взаимозависимые точки: x = npi (sin = 0) — влияют на Cot, Csc, SystemFunction.
 */
public class SinStub extends Sin {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] xs = {
            // Взаимозависимые точки (sin = 0)
            0.0, -Math.PI, -2 * Math.PI,
            // Взаимозависимые точки (sin = +-1, влияют на производные)
            -Math.PI / 2, -3 * Math.PI / 2,
            // Класс 1: (-pi/2, 0), sin < 0
            -0.1, -0.5, -1.0, -1.4,
            // Класс 2: (-pi, -pi/2), sin < 0
            -1.8, -2.0, -2.5, -3.0,
            // Класс 3: (-3pi/2, -pi), sin > 0
            -3.3, -3.5, -4.0, -4.5,
            // Класс 4: (-2pi, -3pi/2), sin > 0
            -5.0, -5.5, -6.0
        };
        for (double x : xs) {
            TABLE.put(x, Math.sin(x));
        }
        // Значения для трансформации Cos: cos(x) = sin(pi/2 - x)
        for (double x : xs) {
            double cx = Math.PI / 2 - x;
            if (!TABLE.containsKey(cx)) {
                TABLE.put(cx, Math.sin(cx));
            }
        }
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
