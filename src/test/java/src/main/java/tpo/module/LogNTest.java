package src.main.java.tpo.module;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульный тест для LogN(base) = ln(x) / ln(base).
 *
 * Область допустимых значений: x > 0, base > 0, base != 1.
 * Зависимость: Ln.
 * Взаимозависимые точки: x = 1 (log_n(1) = 0) -> влияет на SystemFunction.
 */
@DisplayName("LogN = ln(x)/ln(base)")
class LogNTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.01;
    private static LogN log2;
    private static LogN log3;
    private static LogN log10;

    @BeforeAll
    static void setUp() {
        Ln ln = new Ln();
        log2 = new LogN(2, ln);
        log3 = new LogN(3, ln);
        log10 = new LogN(10, ln);
    }

    @Nested
    @DisplayName("log_2(x)")
    class Log2Tests {

        @ParameterizedTest(name = "log_2({0})")
        @CsvSource({"0.5", "2.0", "4.0", "8.0", "10.0"})
        void normalValues(double x) {
            assertEquals(Math.log(x) / Math.log(2), log2.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("log_2(1) = 0 — взаимозависимая точка")
        void log2_of_1() {
            assertEquals(0.0, log2.calculate(1.0, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("log_3(x)")
    class Log3Tests {

        @ParameterizedTest(name = "log_3({0})")
        @CsvSource({"0.5", "2.0", "3.0", "9.0", "10.0"})
        void normalValues(double x) {
            assertEquals(Math.log(x) / Math.log(3), log3.calculate(x, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("log_10(x)")
    class Log10Tests {

        @ParameterizedTest(name = "log_10({0})")
        @CsvSource({"0.5", "2.0", "10.0", "100.0"})
        void normalValues(double x) {
            assertEquals(Math.log(x) / Math.log(10), log10.calculate(x, EPS), DELTA);
        }
    }

    @Nested
    @DisplayName("Недопустимые значения")
    class InvalidValues {

        @Test
        @DisplayName("x <= 0 -> NaN")
        void nonPositive() {
            assertTrue(Double.isNaN(log2.calculate(0.0, EPS)));
            assertTrue(Double.isNaN(log2.calculate(-1.0, EPS)));
        }

        @Test
        @DisplayName("eps <= 0 -> NaN")
        void invalidEps() {
            assertTrue(Double.isNaN(log2.calculate(2.0, 0)));
        }
    }
}
