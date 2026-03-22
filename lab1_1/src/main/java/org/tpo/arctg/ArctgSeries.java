package org.tpo.arctg;

public class ArctgSeries {

    private static final double EPSILON = 1e-10;

    /**
     * Вычисляет arctg(x) через разложение в степенной ряд
     *
     * @param x аргумент функции, должен удовлетворять условию |x| ≤ 1
     * @return приближенное значение arctg(x) в радианах, или NaN если |x| > 1
     */
    public static double arctg(double x) {
        if (Math.abs(x) > 1.0) {
            return Double.NaN;
        }

        // Специальные случаи для быстрого вычисления
        if (x == 0.0) return 0.0;
        if (x == 1.0) return Math.PI / 4;
        if (x == -1.0) return -Math.PI / 4;

        double result = 0.0;
        double term;
        int n = 0;

        do {
            term = calculateTerm(x, n);
            result += term;
            n++;
        } while (Math.abs(term) > EPSILON && n < 1000000);

        return result;
    }

    /**
     * Вычисляет n-й член ряда: (-1)^n * x^(2n+1) / (2n+1)
     *
     * @param x аргумент функции
     * @param n номер члена ряда (начиная с 0)
     * @return значение n-го члена ряда
     */
    public static double calculateTerm(double x, int n) {
        int sign = (n % 2 == 0) ? 1 : -1;
        int exponent = 2 * n + 1;
        double numerator = sign * power(x, exponent);
        double denominator = exponent;
        return numerator / denominator;
    }

    /**
     * Вычисляет x^n (вещественное число в целой степени)
     *
     * @param x основание
     * @param n показатель степени (неотрицательное целое число)
     * @return x^n
     */
    public static double power(double x, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Степень должна быть неотрицательной");
        }
        if (n == 0) return 1.0;
        if (x == 0.0) return 0.0;

        double result = 1.0;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

}
