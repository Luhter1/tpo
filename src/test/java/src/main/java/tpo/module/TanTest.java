package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Tan = sin(x) / cos(x).
 *
 * Область допустимых значений: x != pi/2 + npi (cos(x) != 0).
 * Зависимости: Sin, Cos.
 * Взаимозависимые точки: x = pi/2 + npi (cos = 0) -> NaN.
 */
@DisplayName("Tan = sin/cos")
class TanTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.01;
    private static Tan tan;

    @BeforeAll
    static void setUp() {
        Sin sin = new Sin();
        Cos cos = new Cos(sin);
        tan = new Tan(sin, cos);
    }

    @ParameterizedTest(name = "tan({0})")
    @CsvSource({"-0.5", "-1.0", "-2.0", "-3.0", "-4.0", "-5.0"})
    @DisplayName("Нормальные значения")
    void normalValues(double x) {
        assertEquals(Math.tan(x), tan.calculate(x, EPS), DELTA);
    }

    @Test
    @DisplayName("tan(-pi/2): cos = 0 -> NaN (взаимозависимая точка)")
    void singularity_negHalfPi() {
        assertTrue(Double.isNaN(tan.calculate(-Math.PI / 2, EPS)));
    }

    @Test
    @DisplayName("tan(-3pi/2): cos = 0 -> NaN (взаимозависимая точка)")
    void singularity_neg3HalfPi() {
        assertTrue(Double.isNaN(tan.calculate(-3 * Math.PI / 2, EPS)));
    }

    @Test
    @DisplayName("Недопустимые входы")
    void invalidInputs() {
        assertTrue(Double.isNaN(tan.calculate(Double.NaN, EPS)));
        assertTrue(Double.isNaN(tan.calculate(Double.POSITIVE_INFINITY, EPS)));
        assertTrue(Double.isNaN(tan.calculate(0.5, 0)));
    }
}
