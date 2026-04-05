package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sec;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Sec = 1 / cos(x).
 *
 * Область допустимых значений: x != pi/2 + npi (cos(x) != 0).
 * Зависимость: Cos.
 * Взаимозависимые точки: x = pi/2 + n*pi (cos = 0) -> NaN.
 */
@DisplayName("Sec = 1/cos")
class SecTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.01;
    private static Sec sec;

    @BeforeAll
    static void setUp() {
        sec = new Sec(new Cos());
    }

    @ParameterizedTest(name = "sec({0})")
    @CsvSource({"-0.5", "-1.0", "-2.0", "-3.0", "-4.0", "-5.0"})
    @DisplayName("Нормальные значения")
    void normalValues(double x) {
        assertEquals(1.0 / Math.cos(x), sec.calculate(x, EPS), DELTA);
    }

    @Test
    @DisplayName("sec(-pi/2): cos approx 0 -> NaN (взаимозависимая точка)")
    void singularity_negHalfPi() {
        assertTrue(Double.isNaN(sec.calculate(-Math.PI / 2, EPS)));
    }

    @Test
    @DisplayName("sec(-3pi/2): cos approx 0 -> NaN (взаимозависимая точка)")
    void singularity_neg3HalfPi() {
        assertTrue(Double.isNaN(sec.calculate(-3 * Math.PI / 2, EPS)));
    }

    @Test
    @DisplayName("Недопустимые входы")
    void invalidInputs() {
        assertTrue(Double.isNaN(sec.calculate(Double.NaN, EPS)));
        assertTrue(Double.isNaN(sec.calculate(0.5, 0)));
    }
}
