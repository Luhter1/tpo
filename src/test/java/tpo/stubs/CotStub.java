package tpo.stubs;

import tpo.Cot;
import tpo.Sin;
import tpo.Cos;

public class CotStub extends Cot {
    private final double[] xVals;
    private final double[] yVals;

    public CotStub() {
        super(null, null);
        int n = 500;
        xVals = new double[n];
        yVals = new double[n];
        double step = 2 * Math.PI / (n - 1);
        for (int i = 0; i < n; i++) {
            xVals[i] = -Math.PI + i * step;
            yVals[i] = 1.0 / Math.tan(xVals[i]);
        }
    }

    @Override
    public double calculate(double x, double eps) {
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
