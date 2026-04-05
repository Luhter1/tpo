package tpo.stubs;

import tpo.Log10;
import tpo.Ln;

public class Log10Stub extends Log10 {
    private final double[] xVals;
    private final double[] yVals;

    public Log10Stub() {
        super(null);
        int n = 1000;
        xVals = new double[n];
        yVals = new double[n];
        double step = 100.0 / (n - 1);
        for (int i = 0; i < n; i++) {
            xVals[i] = 0.001 + i * step;
            yVals[i] = Math.log(xVals[i]) / Math.log(10);
        }
    }

    @Override
    public double calculate(double x, double eps) {
        if (x <= 0) return Double.NaN;
        return interpolate(x);
    }

    private double interpolate(double x) {
        if (x <= xVals[0]) return yVals[0];
        if (x >= xVals[xVals.length - 1]) return yVals[yVals.length - 1];
        int lo = 0, hi = xVals.length - 1;
        while (lo < hi - 1) {
            int mid = (lo + hi) >>> 1;
            if (xVals[mid] <= x) lo = mid; else hi = mid;
        }
        double x0 = xVals[lo], y0 = yVals[lo];
        double x1 = xVals[hi], y1 = yVals[hi];
        return y0 + (y1 - y0) * (x - x0) / (x1 - x0);
    }
}
