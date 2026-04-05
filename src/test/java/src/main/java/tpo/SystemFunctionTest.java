package src.main.java.tpo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import src.main.java.tpo.SystemFunction;
import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sec;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Система функций")
class SystemFunctionTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.1;
    private SystemFunction sf;

    @BeforeEach
    void setUp() {
        Sin sin = new Sin();
        Cos cos = new Cos(sin);
        Tan tan = new Tan(sin, cos);
        Cot cot = new Cot(sin, cos);
        Sec sec = new Sec(cos);
        Csc csc = new Csc(sin);
        Ln ln = new Ln();
        LogN log2 = new LogN(2, ln);
        LogN log3 = new LogN(3, ln);
        LogN log10 = new LogN(10, ln);
        sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
    }

    // ================================================================
    //  ТРИГОНОМЕТРИЧЕСКАЯ ВЕТКА (x <= 0)
    // ================================================================

    @Nested
    @DisplayName("Тригонометрическая ветка (x <= 0)")
    class TrigBranch {

        // Класс 1: (-pi/2, 0) — sin < 0, cos > 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"-0.1", "-0.5", "-1.0", "-1.4"})
        @DisplayName("Класс 1: (-pi/2, 0), sin<0, cos>0")
        void class1_negHalfPi_to_0(double x) {
            assertEquals(trigExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // Класс 2: (-pi, -pi/2) — sin < 0, cos < 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"-1.8", "-2.0", "-2.5", "-3.0"})
        @DisplayName("Класс 2: (-pi, -pi/2), sin<0, cos<0")
        void class2_negPi_to_negHalfPi(double x) {
            assertEquals(trigExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // Класс 3: (-3pi/2, -pi) — sin > 0, cos < 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"-3.3", "-3.5", "-4.0", "-4.5"})
        @DisplayName("Класс 3: (-3pi/2, -pi), sin>0, cos<0")
        void class3_neg3HalfPi_to_negPi(double x) {
            assertEquals(trigExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // Класс 4: (-2pi, -3pi/2) — sin > 0, cos > 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"-5.0", "-5.5", "-6.0"})
        @DisplayName("Класс 4: (-2pi, -3pi/2), sin>0, cos>0")
        void class4_neg2Pi_to_neg3HalfPi(double x) {
            assertEquals(trigExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // --- Точки неопределённости: sin(x) = 0 ---

        @Test
        @DisplayName("x = 0: sin(0) = 0 -> NaN")
        void singularity_zero() {
            assertTrue(Double.isNaN(sf.calculate(0.0, EPS)));
        }

        @Test
        @DisplayName("x = -pi: sin(-pi) approx 0 -> NaN")
        void singularity_negPi() {
            assertTrue(Double.isNaN(sf.calculate(-Math.PI, EPS)));
        }

        @Test
        @DisplayName("x = -2pi: sin(-2pi) approx 0 -> NaN")
        void singularity_neg2Pi() {
            assertTrue(Double.isNaN(sf.calculate(-2 * Math.PI, EPS)));
        }

        // --- Точки неопределённости: cos(x) = 0 ---

        @Test
        @DisplayName("x = -pi/2: cos(-pi/2) approx 0 -> NaN")
        void singularity_negHalfPi() {
            assertTrue(Double.isNaN(sf.calculate(-Math.PI / 2, EPS)));
        }

        @Test
        @DisplayName("x = -3pi/2: cos(-3pi/2) approx 0 -> NaN")
        void singularity_neg3HalfPi() {
            assertTrue(Double.isNaN(sf.calculate(-3 * Math.PI / 2, EPS)));
        }
    }

    // ================================================================
    //  ЛОГАРИФМИЧЕСКАЯ ВЕТКА (x > 0)
    // ================================================================

    @Nested
    @DisplayName("Логарифмическая ветка (x > 0)")
    class LogBranch {

        // Класс 1: (0, 1) — ln(x) < 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"0.1", "0.3", "0.5", "0.7", "0.9"})
        @DisplayName("Класс 1: (0, 1), ln<0")
        void class1_0_to_1(double x) {
            assertEquals(logExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // Класс 2: (1, +inf) — ln(x) > 0
        @ParameterizedTest(name = "x = {0}")
        @CsvSource({"1.5", "2.0", "3.0", "5.0", "10.0"})
        @DisplayName("Класс 2: (1, +inf), ln>0")
        void class2_1_to_inf(double x) {
            assertEquals(logExpected(x), sf.calculate(x, EPS), DELTA);
        }

        // --- Точка неопределённости: ln(x) = 0 ---

        @Test
        @DisplayName("x = 1: ln(1) = 0 -> деление на ноль -> NaN")
        void singularity_x1() {
            assertTrue(Double.isNaN(sf.calculate(1.0, EPS)));
        }

        @Test
        @DisplayName("Около x = 1 слева и справа: конечные значения")
        void nearSingularity_x1() {
            assertFalse(Double.isNaN(sf.calculate(0.99, EPS)));
            assertFalse(Double.isNaN(sf.calculate(1.01, EPS)));
        }
    }

    // ================================================================
    //  ГРАНИЧНЫЕ СЛУЧАИ
    // ================================================================

    @Nested
    @DisplayName("Граничные случаи")
    class EdgeCases {

        @Test
        @DisplayName("x = NaN -> NaN")
        void nanInput() {
            assertTrue(Double.isNaN(sf.calculate(Double.NaN, EPS)));
        }

        @Test
        @DisplayName("x = +inf -> NaN")
        void positiveInfinity() {
            assertTrue(Double.isNaN(sf.calculate(Double.POSITIVE_INFINITY, EPS)));
        }

        @Test
        @DisplayName("x = -inf -> NaN")
        void negativeInfinity() {
            assertTrue(Double.isNaN(sf.calculate(Double.NEGATIVE_INFINITY, EPS)));
        }

        @Test
        @DisplayName("eps <= 0 -> NaN")
        void invalidEps() {
            assertTrue(Double.isNaN(sf.calculate(0.5, 0)));
            assertTrue(Double.isNaN(sf.calculate(-1.0, 0)));
            assertTrue(Double.isNaN(sf.calculate(0.5, -1)));
            assertTrue(Double.isNaN(sf.calculate(-1.0, -1)));
        }

        @Test
        @DisplayName("Граница веток: x = 0 (trig) -> NaN, x = 0.001 (log) -> конечное")
        void branchBoundary() {
            assertTrue(Double.isNaN(sf.calculate(0.0, EPS)));
            assertFalse(Double.isNaN(sf.calculate(0.001, EPS)));
        }
    }

    // ================================================================
    //  Эталонные реализации через Math
    // ================================================================

    private static double trigExpected(double x) {
        double s = Math.sin(x);
        double c = Math.cos(x);
        double t = Math.tan(x);
        double cotVal = c / s;
        double secVal = 1.0 / c;
        double cscVal = 1.0 / s;

        double result = c * cscVal;
        result = result + secVal;
        result = result / s;
        result = result + s;
        result = result + (cotVal - cotVal);
        result = result / (s + s);
        result = result + (t - (c + ((cotVal * s) * t)));
        result = result - ((cscVal + c) * s);
        return result;
    }

    private static double logExpected(double x) {
        double lnVal = Math.log(x);
        double log2Val = Math.log(x) / Math.log(2);
        double log3Val = Math.log(x) / Math.log(3);
        double log10Val = Math.log(x) / Math.log(10);

        double ratio = log2Val / log2Val;
        double pow3 = Math.pow(ratio, 3);

        double first = ((((lnVal - log2Val) - lnVal) - log2Val) - (pow3 + log2Val));
        double second = ((((log3Val + log2Val) / lnVal) / lnVal) - (lnVal / (log3Val * log10Val)));

        return first - second;
    }
}
