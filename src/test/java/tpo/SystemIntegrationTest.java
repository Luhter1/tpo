package tpo;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tpo.stubs.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Интеграционное тестирование системы функций.
 *
 * Стратегия: восходящая (bottom-up) интеграция по одному модулю.
 *
 * Граф зависимостей:
 *   Sin (базовая, ряд Тейлора)
 *     -> Cos, Csc
 *       Cos -> Tan, Cot, Sec
 *   Ln  (базовая, разложение в ряд)
 *     -> Log2, Log3, Log10
 *   Все -> SystemFunction
 *
 * Шаги интеграции:
 *   0) Все заглушки — проверка правильности сборки формулы
 *   1) Реальный Sin  — проверка базового тригонометрического модуля
 *   2) Реальный Ln   — проверка базового логарифмического модуля
 *   3) Реальные Cos, Csc (через реальный Sin)
 *   4) Реальные Tan, Cot, Sec (через верифицированные Sin, Cos)
 *   5) Реальные Log2, Log3, Log10 (через верифицированный Ln)
 *   6) Все реальные модули — полная система
 */
public class SystemIntegrationTest {

    private static final double EPS = 1e-6;
    private static final double TOLERANCE = 1e-2; // допуск с учётом линейной интерполяции в заглушках и больших значений функции

    // ==================== Эталонная функция (Math) ====================

    private double referenceValue(double x) {
        if (x <= 0) {
            double sinVal = Math.sin(x);
            double cosVal = Math.cos(x);
            double tanVal = Math.tan(x);
            double cotVal = 1.0 / Math.tan(x);
            double secVal = 1.0 / Math.cos(x);
            double cscVal = 1.0 / Math.sin(x);

            double result = cosVal * cscVal;
            result = result + secVal;
            result = result / sinVal;
            result = result + sinVal;
            result = result + (cotVal - cotVal);
            result = result / (sinVal + sinVal);
            result = result + (tanVal - (cosVal + ((cotVal * sinVal) * tanVal)));
            result = result - ((cscVal + cosVal) * sinVal);
            return result;
        } else {
            double lnVal = Math.log(x);
            double log2Val = Math.log(x) / Math.log(2);
            double log3Val = Math.log(x) / Math.log(3);
            double log10Val = Math.log(x) / Math.log(10);

            double ratio = log2Val / log2Val;
            double pow3 = ratio * ratio * ratio;

            double first = ((((lnVal - log2Val) - lnVal) - log2Val)
                    - (pow3 + log2Val));

            double second = ((((log3Val + log2Val) / lnVal) / lnVal)
                    - (lnVal / (log3Val * log10Val)));

            return first - second;
        }
    }

    // ==================== Шаг 0: Все заглушки ====================

    @Nested
    @DisplayName("Шаг 0: Все заглушки — проверка структуры формулы")
    class AllStubsTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            sf = new SystemFunction(
                    new SinStub(), new CosStub(), new TanStub(),
                    new CotStub(), new SecStub(), new CscStub(),
                    new LnStub(), new Log2Stub(), new Log3Stub(), new Log10Stub()
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -0.5, -2.0, -Math.PI / 4, -Math.PI / 3})
        @DisplayName("Тригонометрическая ветка (x <= 0)")
        void testTrigBranch(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                assertTrue(Double.isNaN(actual) || Double.isInfinite(actual),
                        "Expected NaN/Inf for x=" + x);
            } else {
                assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
            }
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 2.0, 3.0, 5.0, 10.0})
        @DisplayName("Логарифмическая ветка (x > 0)")
        void testLogBranch(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
        }
    }

    // ==================== Шаг 1: Реальный Sin ====================

    @Nested
    @DisplayName("Шаг 1: Интеграция Sin (реальный) + остальные заглушки")
    class RealSinTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin realSin = new Sin();
            sf = new SystemFunction(
                    realSin, new CosStub(), new TanStub(),
                    new CotStub(), new SecStub(), new CscStub(),
                    new LnStub(), new Log2Stub(), new Log3Stub(), new Log10Stub()
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -0.5, -2.0, -Math.PI / 4, -Math.PI / 3})
        @DisplayName("Sin реальный, тригонометрическая ветка")
        void testWithRealSin(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                assertTrue(Double.isNaN(actual) || Double.isInfinite(actual),
                        "Expected NaN/Inf for x=" + x);
            } else {
                assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
            }
        }
    }

    // ==================== Шаг 2: Реальный Ln ====================

    @Nested
    @DisplayName("Шаг 2: Интеграция Ln (реальный) + тригонометрические заглушки")
    class RealLnTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Ln realLn = new Ln();
            sf = new SystemFunction(
                    new SinStub(), new CosStub(), new TanStub(),
                    new CotStub(), new SecStub(), new CscStub(),
                    realLn, new Log2Stub(), new Log3Stub(), new Log10Stub()
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 2.0, 3.0, 5.0, 10.0})
        @DisplayName("Ln реальный, логарифмическая ветка")
        void testWithRealLn(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
        }
    }

    // ==================== Шаг 3: Реальные Cos, Csc ====================

    @Nested
    @DisplayName("Шаг 3: Интеграция Cos, Csc (через реальный Sin)")
    class RealCosCscTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin realSin = new Sin();
            Cos realCos = new Cos(realSin);
            Csc realCsc = new Csc(realSin);
            sf = new SystemFunction(
                    realSin, realCos, new TanStub(),
                    new CotStub(), new SecStub(), realCsc,
                    new LnStub(), new Log2Stub(), new Log3Stub(), new Log10Stub()
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -0.5, -2.0, -Math.PI / 4, -Math.PI / 3})
        @DisplayName("Sin, Cos, Csc реальные")
        void testWithRealCosCsc(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                assertTrue(Double.isNaN(actual) || Double.isInfinite(actual),
                        "Expected NaN/Inf for x=" + x);
            } else {
                assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
            }
        }
    }

    // ==================== Шаг 4: Реальные Tan, Cot, Sec ====================

    @Nested
    @DisplayName("Шаг 4: Интеграция Tan, Cot, Sec (через верифицированные Sin, Cos)")
    class RealTanCotSecTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin realSin = new Sin();
            Cos realCos = new Cos(realSin);
            Tan realTan = new Tan(realSin, realCos);
            Cot realCot = new Cot(realSin, realCos);
            Sec realSec = new Sec(realCos);
            Csc realCsc = new Csc(realSin);
            sf = new SystemFunction(
                    realSin, realCos, realTan,
                    realCot, realSec, realCsc,
                    new LnStub(), new Log2Stub(), new Log3Stub(), new Log10Stub()
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -0.5, -2.0, -Math.PI / 4, -Math.PI / 3})
        @DisplayName("Все тригонометрические реальные")
        void testAllTrigReal(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                assertTrue(Double.isNaN(actual) || Double.isInfinite(actual),
                        "Expected NaN/Inf for x=" + x);
            } else {
                assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
            }
        }
    }

    // ==================== Шаг 5: Реальные Log2, Log3, Log10 ====================

    @Nested
    @DisplayName("Шаг 5: Интеграция Log2, Log3, Log10 (через реальный Ln)")
    class RealLogFunctionsTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Ln realLn = new Ln();
            Log2 realLog2 = new Log2(realLn);
            Log3 realLog3 = new Log3(realLn);
            Log10 realLog10 = new Log10(realLn);
            sf = new SystemFunction(
                    new SinStub(), new CosStub(), new TanStub(),
                    new CotStub(), new SecStub(), new CscStub(),
                    realLn, realLog2, realLog3, realLog10
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 2.0, 3.0, 5.0, 10.0})
        @DisplayName("Все логарифмические реальные")
        void testAllLogsReal(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
        }
    }

    // ==================== Шаг 6: Все реальные ====================

    @Nested
    @DisplayName("Шаг 6: Полная система — все модули реальные")
    class AllRealTest {

        private SystemFunction sf;

        @BeforeEach
        void setUp() {
            Sin realSin = new Sin();
            Cos realCos = new Cos(realSin);
            Tan realTan = new Tan(realSin, realCos);
            Cot realCot = new Cot(realSin, realCos);
            Sec realSec = new Sec(realCos);
            Csc realCsc = new Csc(realSin);
            Ln realLn = new Ln();
            Log2 realLog2 = new Log2(realLn);
            Log3 realLog3 = new Log3(realLn);
            Log10 realLog10 = new Log10(realLn);
            sf = new SystemFunction(
                    realSin, realCos, realTan,
                    realCot, realSec, realCsc,
                    realLn, realLog2, realLog3, realLog10
            );
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, -0.5, -2.0, -Math.PI / 4, -Math.PI / 3, -0.1})
        @DisplayName("Полная система, тригонометрическая ветка")
        void testFullTrig(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                assertTrue(Double.isNaN(actual) || Double.isInfinite(actual),
                        "Expected NaN/Inf for x=" + x);
            } else {
                assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
            }
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 2.0, 3.0, 5.0, 10.0})
        @DisplayName("Полная система, логарифмическая ветка")
        void testFullLog(double x) {
            double expected = referenceValue(x);
            double actual = sf.calculate(x, EPS);
            assertEquals(expected, actual, TOLERANCE, "Failed for x=" + x);
        }

        @Test
        @DisplayName("Граничная точка x = 0 — неопределена (sin(0)=0)")
        void testBoundaryZero() {
            assertTrue(Double.isNaN(sf.calculate(0, EPS)) || Double.isInfinite(sf.calculate(0, EPS)));
        }

        @Test
        @DisplayName("x = 1 — неопределена (ln(1)=0 в знаменателе)")
        void testBoundaryOne() {
            assertTrue(Double.isNaN(sf.calculate(1, EPS)) || Double.isInfinite(sf.calculate(1, EPS)));
        }
    }

    // ==================== Модульные тесты базовых функций ====================

    @Nested
    @DisplayName("Модульные тесты Sin (ряд Тейлора)")
    class SinUnitTest {

        private Sin sin;

        @BeforeEach
        void setUp() {
            sin = new Sin();
        }

        @ParameterizedTest
        @ValueSource(doubles = {0, Math.PI / 6, Math.PI / 4, Math.PI / 3, Math.PI / 2,
                Math.PI, -Math.PI / 2, -Math.PI, 2 * Math.PI, -3.14})
        @DisplayName("Sin: сравнение с Math.sin")
        void testSin(double x) {
            assertEquals(Math.sin(x), sin.calculate(x, EPS), 1e-6, "Failed for x=" + x);
        }
    }

    @Nested
    @DisplayName("Модульные тесты Ln (разложение в ряд)")
    class LnUnitTest {

        private Ln ln;

        @BeforeEach
        void setUp() {
            ln = new Ln();
        }

        @ParameterizedTest
        @ValueSource(doubles = {0.5, 1.0, 2.0, 3.0, 5.0, 10.0, 0.1, 50.0})
        @DisplayName("Ln: сравнение с Math.log")
        void testLn(double x) {
            assertEquals(Math.log(x), ln.calculate(x, EPS), 1e-5, "Failed for x=" + x);
        }

        @Test
        @DisplayName("Ln: x <= 0 возвращает NaN")
        void testLnUndefined() {
            assertTrue(Double.isNaN(ln.calculate(0, EPS)));
            assertTrue(Double.isNaN(ln.calculate(-1, EPS)));
        }
    }
}
