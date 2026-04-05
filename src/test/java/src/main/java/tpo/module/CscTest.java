package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sin;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Csc = 1 / sin(x).
 *
 * Область допустимых значений: x != npi (sin(x) != 0).
 * Зависимость: Sin.
 * Взаимозависимые точки: x = n*pi (sin = 0) -> NaN.
 */
@DisplayName("Csc = 1/sin")
class CscTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.01;
    private static Csc csc;

    @BeforeAll
    static void setUp() {
        csc = new Csc(new Sin());
    }

    @ParameterizedTest(name = "csc({0})")
    @CsvSource({"-0.5", "-1.0", "-2.0", "-3.0", "-4.0", "-5.0"})
    @DisplayName("Нормальные значения")
    void normalValues(double x) {
        assertEquals(1.0 / Math.sin(x), csc.calculate(x, EPS), DELTA);
    }

    @Test
    @DisplayName("csc(0): sin = 0 -> NaN (взаимозависимая точка)")
    void singularity_zero() {
        assertTrue(Double.isNaN(csc.calculate(0.0, EPS)));
    }

    @Test
    @DisplayName("csc(-pi): sin approx 0 -> NaN (взаимозависимая точка)")
    void singularity_negPi() {
        assertTrue(Double.isNaN(csc.calculate(-Math.PI, EPS)));
    }

    @Test
    @DisplayName("csc(-2pi): sin approx 0 -> NaN")
    void singularity_neg2Pi() {
        assertTrue(Double.isNaN(csc.calculate(-2 * Math.PI, EPS)));
    }

    @Test
    @DisplayName("Недопустимые входы")
    void invalidInputs() {
        assertTrue(Double.isNaN(csc.calculate(Double.NaN, EPS)));
        assertTrue(Double.isNaN(csc.calculate(0.5, 0)));
    }
}
