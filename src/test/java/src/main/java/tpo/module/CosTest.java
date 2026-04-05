package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Sin;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для Cos = sin(pi/2 - x).
 *
 * Область допустимых значений: x in (-infty, +infty).
 * Зависимость: Sin.
 * Взаимозависимые точки: x = pi/2 + npi (cos = 0) — влияют на Tan, Sec.
 */
@DisplayName("Cos = sin(pi/2 - x)")
class CosTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-4;
    private static Cos cos;

    @BeforeAll
    static void setUp() {
        cos = new Cos(new Sin());
    }

    @Nested
    @DisplayName("Корректные значения")
    class NormalValues {

        @ParameterizedTest(name = "cos({0})")
        @CsvSource({
            "-0.5", "-1.0", "-2.0", "-3.0",
            "-3.5", "-4.0", "-5.0", "-6.0"
        })
        void normalValues(double x) {
            assertEquals(Math.cos(x), cos.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("cos(0) = 1")
        void zero() {
            assertEquals(1.0, cos.calculate(0.0, EPS), DELTA);
        }

        @Test
        @DisplayName("cos(-pi/2) approx 0 — взаимозависимая точка")
        void negHalfPi() {
            assertEquals(Math.cos(-Math.PI / 2), cos.calculate(-Math.PI / 2, EPS), DELTA);
        }

        @Test
        @DisplayName("cos(-pi) = -1")
        void negPi() {
            assertEquals(-1.0, cos.calculate(-Math.PI, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("Недопустимые значения")
    class InvalidValues {

        @Test
        void invalidInputs() {
            assertTrue(Double.isNaN(cos.calculate(Double.NaN, EPS)));
            assertTrue(Double.isNaN(cos.calculate(Double.POSITIVE_INFINITY, EPS)));
            assertTrue(Double.isNaN(cos.calculate(0.5, 0)));
        }
    }
}
