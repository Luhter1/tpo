package src.main.java.tpo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;
import src.main.java.tpo.stub.*;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sec;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Интеграция: пошаговая замена заглушек")
class IntegrationTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 0.5; // Увеличенная погрешность для учёта смешения stub + real

    // ============================================================
    //  Step 1: SIN РЕАЛЬНЫЙ, остальные — заглушки
    //  Обоснование: Sin — базовый тригонометрический модуль,
    //  вычисляется рядом Тейлора, не имеет зависимостей.
    // ============================================================

    @Nested
    @DisplayName("Step 1: Sin реальный")
    class Step1_SinReal {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin sin = new Sin();              // РЕАЛЬНЫЙ
            Cos cos = new CosStub(sin);
            Tan tan = new TanStub(sin, cos);
            Cot cot = new CotStub(sin, cos);
            Sec sec = new SecStub(cos);
            Csc csc = new CscStub(sin);
            Ln ln = new LnStub();
            LogN log2 = new LogNStub(2, ln);
            LogN log3 = new LogNStub(3, ln);
            LogN log10 = new LogNStub(10, ln);
            sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"-0.5", "-2.0", "-4.0"})
        @DisplayName("Trig branch: Sin реальный, остальные заглушки")
        void trigBranch(double x) {
            double expected = trigExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"0.5", "2.0"})
        @DisplayName("Log branch: заглушки")
        void logBranch(double x) {
            double expected = logExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }
    }

    // ============================================================
    //  Step 2: LN РЕАЛЬНЫЙ, остальные — заглушки
    //  Обоснование: Ln — базовый логарифмический модуль,
    //  вычисляется рядом Тейлора, не имеет зависимостей.
    // ============================================================

    @Nested
    @DisplayName("Step 2: Ln реальный")
    class Step2_LnReal {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin sin = new SinStub();
            Cos cos = new CosStub(sin);
            Tan tan = new TanStub(sin, cos);
            Cot cot = new CotStub(sin, cos);
            Sec sec = new SecStub(cos);
            Csc csc = new CscStub(sin);
            Ln ln = new Ln();                // РЕАЛЬНЫЙ
            LogN log2 = new LogNStub(2, ln);
            LogN log3 = new LogNStub(3, ln);
            LogN log10 = new LogNStub(10, ln);
            sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"-0.5", "-2.0"})
        @DisplayName("Trig branch: заглушки (Ln не влияет)")
        void trigBranch(double x) {
            double expected = trigExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"0.5", "2.0", "5.0"})
        @DisplayName("Log branch: Ln реальный, LogN — заглушки")
        void logBranch(double x) {
            double expected = logExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }
    }

    // ============================================================
    //  Step 3: COS РЕАЛЬНЫЙ (зависит от реального Sin)
    //  Обоснование: Cos = sin(pi/2 - x). Зависит от Sin,
    //  который уже проверен на Step 1. Теперь проверяем,
    //  что Cos корректно использует реальный Sin.
    // ============================================================

    @Nested
    @DisplayName("Step 3: Cos реальный")
    class Step3_CosReal {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin sin = new Sin();              // РЕАЛЬНЫЙ
            Cos cos = new Cos(sin);           // РЕАЛЬНЫЙ (использует реальный Sin)
            Tan tan = new TanStub(sin, cos);
            Cot cot = new CotStub(sin, cos);
            Sec sec = new SecStub(cos);
            Csc csc = new CscStub(sin);
            Ln ln = new LnStub();
            LogN log2 = new LogNStub(2, ln);
            LogN log3 = new LogNStub(3, ln);
            LogN log10 = new LogNStub(10, ln);
            sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"-0.5", "-2.0", "-4.0"})
        @DisplayName("Trig: Sin+Cos реальные, производные — заглушки")
        void trigBranch(double x) {
            double expected = trigExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }
    }

    // ============================================================
    //  Step 4: ВСЕ ТРИГОНОМЕТРИЧЕСКИЕ МОДУЛИ РЕАЛЬНЫЕ
    //  Обоснование: Tan, Cot, Sec, Csc зависят от Sin и Cos,
    //  которые уже реальны с Step 3. Проверяем корректность
    //  интеграции всех тригонометрических функций.
    // ============================================================

    @Nested
    @DisplayName("Step 4: Tan,Cot,Sec,Csc реальные")
    class Step4_DerivedTrigReal {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin sin = new Sin();
            Cos cos = new Cos(sin);
            Tan tan = new Tan(sin, cos);      // РЕАЛЬНЫЙ
            Cot cot = new Cot(sin, cos);      // РЕАЛЬНЫЙ
            Sec sec = new Sec(cos);           // РЕАЛЬНЫЙ
            Csc csc = new Csc(sin);           // РЕАЛЬНЫЙ
            Ln ln = new LnStub();
            LogN log2 = new LogNStub(2, ln);
            LogN log3 = new LogNStub(3, ln);
            LogN log10 = new LogNStub(10, ln);
            sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"-0.5", "-1.0", "-2.0", "-2.5", "-3.5", "-4.0", "-5.5"})
        @DisplayName("Trig: все реальные")
        void trigBranch(double x) {
            double expected = trigExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("Trig сингулярности")
        void trigSingularities() {
            assertTrue(Double.isNaN(sf.calculate(0.0, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-Math.PI / 2, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-Math.PI, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-3 * Math.PI / 2, EPS)));
        }

        @ParameterizedTest(name = "x={0}")
        @CsvSource({"0.5", "2.0"})
        @DisplayName("Log: заглушки")
        void logBranch(double x) {
            double expected = logExpected(x);
            assertEquals(expected, sf.calculate(x, EPS), DELTA);
        }
    }

    // ============================================================
    //  Step 5: ПОЛНАЯ ИНТЕГРАЦИЯ — все модули реальные
    //  Обоснование: LogN = ln(x)/ln(base) зависит от Ln,
    //  который проверен на Step 2. Это финальный шаг —
    //  все модули теперь реальные.
    // ============================================================

    @Nested
    @DisplayName("Step 5: Полная интеграция (все реальные)")
    class Step5_FullIntegration {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin sin = new Sin();
            Cos cos = new Cos(sin);
            Tan tan = new Tan(sin, cos);
            Cot cot = new Cot(sin, cos);
            Sec sec = new Sec(cos);
            Csc csc = new Csc(sin);
            Ln ln = new Ln();                // РЕАЛЬНЫЙ
            LogN log2 = new LogN(2, ln);      // РЕАЛЬНЫЙ
            LogN log3 = new LogN(3, ln);      // РЕАЛЬНЫЙ
            LogN log10 = new LogN(10, ln);    // РЕАЛЬНЫЙ
            sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);
        }

        @ParameterizedTest(name = "trig x={0}")
        @CsvSource({"-0.5", "-1.0", "-2.0", "-3.0", "-4.0", "-5.5"})
        @DisplayName("Trig branch: полная интеграция")
        void trigBranch(double x) {
            assertEquals(trigExpected(x), sf.calculate(x, EPS), DELTA);
        }

        @ParameterizedTest(name = "log x={0}")
        @CsvSource({"0.5", "2.0", "3.0", "5.0", "10.0"})
        @DisplayName("Log branch: полная интеграция")
        void logBranch(double x) {
            assertEquals(logExpected(x), sf.calculate(x, EPS), DELTA);
        }

        @Test
        @DisplayName("Все сингулярности")
        void allSingularities() {
            // Trig
            assertTrue(Double.isNaN(sf.calculate(0.0, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-Math.PI / 2, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-Math.PI, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-3 * Math.PI / 2, EPS)));
            assertTrue(Double.isNaN(sf.calculate(-2 * Math.PI, EPS)));
            // Log
            assertTrue(Double.isNaN(sf.calculate(1.0, EPS)));
        }

        @Test
        @DisplayName("Граничные случаи")
        void edgeCases() {
            assertTrue(Double.isNaN(sf.calculate(Double.NaN, EPS)));
            assertTrue(Double.isNaN(sf.calculate(Double.POSITIVE_INFINITY, EPS)));
            assertTrue(Double.isNaN(sf.calculate(Double.NEGATIVE_INFINITY, EPS)));
        }
    }

    // ================================================================
    //  Эталонные вычисления через Math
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
