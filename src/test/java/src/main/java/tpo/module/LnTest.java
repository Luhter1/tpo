package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.log.Ln;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Ln (натуральный логарифм, ряд Тейлора).
 *
 * Область допустимых значений: x in (0, +infty).
 * Базовая функция — не зависит от других модулей.
 * Взаимозависимые точки: x = 1 (ln = 0) — влияет на LogN, SystemFunction.
 */
@DisplayName("Ln — ряд Тейлора")
class LnTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.001;
    private static Ln ln;

    @BeforeAll
    static void setUp() {
        ln = new Ln();
    }

    @Nested
    @DisplayName("Корректные значения")
    class NormalValues {

        @ParameterizedTest(name = "ln({0})")
        @CsvSource({"0.1", "0.3", "0.5", "0.7", "0.9"})
        @DisplayName("Класс 1: (0, 1), ln < 0")
        void class1_0_to_1(double x) {
            assertEquals(Math.log(x), ln.calculate(x, EPS), DELTA);
        }

        @ParameterizedTest(name = "ln({0})")
        @CsvSource({"1.5", "2.0", "3.0", "5.0", "10.0"})
        @DisplayName("Класс 2: (1, +infty), ln > 0")
        void class2_1_to_inf(double x) {
            assertEquals(Math.log(x), ln.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("ln(1) = 0 — взаимозависимая точка")
        void ln1() {
            assertEquals(0.0, ln.calculate(1.0, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("Недопустимые значения")
    class InvalidValues {

        @Test
        @DisplayName("x <= 0 -> NaN")
        void nonPositive() {
            assertTrue(Double.isNaN(ln.calculate(0.0, EPS)));
            assertTrue(Double.isNaN(ln.calculate(-1.0, EPS)));
        }

        @Test
        @DisplayName("x = NaN, +-infty -> NaN")
        void specialValues() {
            assertTrue(Double.isNaN(ln.calculate(Double.NaN, EPS)));
            assertTrue(Double.isNaN(ln.calculate(Double.POSITIVE_INFINITY, EPS)));
            assertTrue(Double.isNaN(ln.calculate(Double.NEGATIVE_INFINITY, EPS)));
        }

        @Test
        @DisplayName("eps <= 0 -> NaN")
        void invalidEps() {
            assertTrue(Double.isNaN(ln.calculate(0.5, 0)));
            assertTrue(Double.isNaN(ln.calculate(0.5, -1)));
        }
    }
}
