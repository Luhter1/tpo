package src.main.java.tpo.stub;

import src.main.java.tpo.log.Ln;

import java.util.HashMap;
import java.util.Map;

/**
 * Табличная заглушка для Ln.
 *
 * Область допустимых значений: x in (0, +infty).
 * Взаимозависимые точки: x = 1 (ln = 0) — влияет на LogN, SystemFunction.
 * Также хранит значения ln(2), ln(3), ln(10) — знаменатели LogN.
 */
public class LnStub extends Ln {
    private static final Map<Double, Double> TABLE = new HashMap<>();

    static {
        double[] xs = {
            // Взаимозависимая точка (ln = 0)
            1.0,
            // Класс 1: (0, 1), ln < 0
            0.1, 0.3, 0.5, 0.7, 0.9, 0.99,
            // Класс 2: (1, +infty), ln > 0
            1.01, 1.5, 2.0, 3.0, 5.0, 10.0,
            // Основания логарифмов (знаменатели LogN)
            // 2.0, 3.0, 10.0 уже включены выше
        };
        for (double x : xs) {
            TABLE.put(x, Math.log(x));
        }
    }

    @Override
    public double calculate(double x, double eps) {
        return TABLE.getOrDefault(x, Double.NaN);
    }
}
