import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.tpo.arctg.ArctgSeries;

class ArctgSeriesTest {

    private static final double DOUBLE_EPSILON = 1e-9;

    // Тесты граничных значений

    @Test
    void testArctgZero() {
        double result = ArctgSeries.arctg(0.0);
        assertEquals(0.0, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgOne() {
        double result = ArctgSeries.arctg(1.0);
        double expected = Math.PI / 4;
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgMinusOne() {
        double result = ArctgSeries.arctg(-1.0);
        double expected = -Math.PI / 4;
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    // Тесты значений внутри интервала

    @Test
    void testArctgZeroPointFive() {
        double result = ArctgSeries.arctg(0.5);
        double expected = Math.atan(0.5);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgZeroPointTwoFive() {
        double result = ArctgSeries.arctg(0.25);
        double expected = Math.atan(0.25);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgZeroPointSevenFive() {
        double result = ArctgSeries.arctg(0.75);
        double expected = Math.atan(0.75);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgMinusZeroPointFive() {
        double result = ArctgSeries.arctg(-0.5);
        double expected = Math.atan(-0.5);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgZeroPointOne() {
        double result = ArctgSeries.arctg(0.1);
        double expected = Math.atan(0.1);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgZeroPointZeroOne() {
        double result = ArctgSeries.arctg(0.01);
        double expected = Math.atan(0.01);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    @Test
    void testArctgZeroPointNineNine() {
        double result = ArctgSeries.arctg(0.99);
        double expected = Math.atan(0.99);
        assertEquals(expected, result, DOUBLE_EPSILON);
    }

    // Сравнение с Math.atan()

    @Test
    void testComparisonWithMathAtan() {
        double[] xValues = {0.0, 0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.8, 0.9, 1.0,
                           -0.1, -0.2, -0.3, -0.4, -0.5, -0.6, -0.7, -0.8, -0.9, -1.0};

        for (double x : xValues) {
            double result = ArctgSeries.arctg(x);
            double expected = Math.atan(x);
            assertEquals(expected, result, DOUBLE_EPSILON);
        }
    }

    // Тесты обработки значений вне области определения

    @Test
    void testArctgReturnsNaNForInvalidArguments() {
        double[] invalidValues = {1.1, 2.0, 10.0, -1.5, -2.5, Double.POSITIVE_INFINITY, Double.NaN, Double.NEGATIVE_INFINITY};

        for (double x : invalidValues) {
            double result = ArctgSeries.arctg(x);
            assertTrue(Double.isNaN(result), "arctg(" + x + ") должен возвращать NaN");
        }
    }

    // Тесты симметрии

    @Test
    void testOddFunctionProperty() {
        double[] xValues = {0.1, 0.25, 0.5, 0.75, 1.0};
        for (double x : xValues) {
            double positive = ArctgSeries.arctg(x);
            double negative = ArctgSeries.arctg(-x);
            assertEquals(positive, -negative, DOUBLE_EPSILON);
        }
    }

    // Тесты монотонности

    @Test
    void testMonotonicity() {
        double prevValue = ArctgSeries.arctg(0.0);
        for (int i = 1; i <= 10; i++) {
            double x = i / 10.0;
            double currentValue = ArctgSeries.arctg(x);
            assertTrue(currentValue > prevValue);
            prevValue = currentValue;
        }
    }

    // Тест первой производной

    @Test
    void testDerivativeAtZero() {
        double h = 1e-6;
        double derivative = (ArctgSeries.arctg(h) - ArctgSeries.arctg(-h)) / (2 * h);
        assertEquals(1.0, derivative, 1e-5);
    }

    // Тесты с очень малыми значениями

    @Test
    void testVerySmallValues() {
        double[] smallValues = {1e-10, 1e-15, 1e-20};
        for (double x : smallValues) {
            double result = ArctgSeries.arctg(x);
            assertEquals(x, result, DOUBLE_EPSILON);
        }
    }
}
