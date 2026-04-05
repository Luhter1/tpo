package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Sin;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Cot = cos(x) / sin(x).
 *
 * Область допустимых значений: x != npi (sin(x) != 0).
 * Зависимости: Sin, Cos.
 * Взаимозависимые точки: x = npi (sin = 0) -> NaN.
 */
@DisplayName("Cot = cos/sin")
class CotTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.01;
    private static Cot cot;

    @BeforeAll
    static void setUp() {
        Sin sin = new Sin();
        Cos cos = new Cos(sin);
        cot = new Cot(sin, cos);
    }

    @ParameterizedTest(name = "cot({0})")
    @CsvSource({"-0.5", "-1.0", "-2.0", "-3.0", "-4.0", "-5.0"})
    @DisplayName("Нормальные значения")
    void normalValues(double x) {
        assertEquals(Math.cos(x) / Math.sin(x), cot.calculate(x, EPS), DELTA);
    }

    @Test
    @DisplayName("cot(0): sin = 0 -> NaN (взаимозависимая точка)")
    void singularity_zero() {
        assertTrue(Double.isNaN(cot.calculate(0.0, EPS)));
    }

    @Test
    @DisplayName("cot(-2pi): sin approx 0  NaN (взаимозависимая точка)")
    void singularity_neg2Pi() {
        assertTrue(Double.isNaN(cot.calculate(-2 * Math.PI, EPS)));
    }

    @Test
    @DisplayName("Недопустимые входы")
    void invalidInputs() {
        assertTrue(Double.isNaN(cot.calculate(Double.NaN, EPS)));
        assertTrue(Double.isNaN(cot.calculate(Double.POSITIVE_INFINITY, EPS)));
    }
}
