package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Sin;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Sin (ряд Тейлора).
 *
 * Область допустимых значений: x in (-infty, +infty).
 * Базовая функция — не зависит от других модулей.
 */
@DisplayName("Sin — ряд Тейлора")
class SinTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-4;
    private static Sin sin;

    @BeforeAll
    static void setUp() {
        sin = new Sin();
    }

    @Nested
    @DisplayName("Корректные значения")
    class NormalValues {

        @ParameterizedTest(name = "sin({0})")
        @CsvSource({
            "-0.5", "-1.0", "-1.5",
            "-2.0", "-2.5", "-3.0",
            "-3.5", "-4.0", "-4.5",
            "-5.0", "-5.5", "-6.0"
        })
        @DisplayName("Классы эквивалентности: нормальные значения")
        void normalValues(double x) {
            assertEquals(Math.sin(x), sin.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("sin(0) = 0")
        void zero() {
            assertEquals(0.0, sin.calculate(0.0, EPS), DELTA);
        }

        @Test
        @DisplayName("sin(-pi/2) = -1")
        void negHalfPi() {
            assertEquals(-1.0, sin.calculate(-Math.PI / 2, EPS), DELTA);
        }

        @Test
        @DisplayName("sin(-pi) approx 0")
        void negPi() {
            assertEquals(Math.sin(-Math.PI), sin.calculate(-Math.PI, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("Недопустимые значения")
    class InvalidValues {

        @Test
        @DisplayName("x = NaN -> NaN")
        void nanInput() {
            assertTrue(Double.isNaN(sin.calculate(Double.NaN, EPS)));
        }

        @Test
        @DisplayName("x = +infty -> NaN")
        void posInf() {
            assertTrue(Double.isNaN(sin.calculate(Double.POSITIVE_INFINITY, EPS)));
        }

        @Test
        @DisplayName("x = -infty -> NaN")
        void negInf() {
            assertTrue(Double.isNaN(sin.calculate(Double.NEGATIVE_INFINITY, EPS)));
        }

        @Test
        @DisplayName("eps <= 0 -> NaN")
        void invalidEps() {
            assertTrue(Double.isNaN(sin.calculate(0.5, 0)));
            assertTrue(Double.isNaN(sin.calculate(0.5, -1)));
        }
    }
}
