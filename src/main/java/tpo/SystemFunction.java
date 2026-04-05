package src.main.java.tpo;

import java.util.function.BiFunction;

import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sec;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

public class SystemFunction {
    private final Sin sin;
    private final Cos cos;
    private final Tan tan;
    private final Cot cot;
    private final Sec sec;
    private final Csc csc;
    private final Ln ln;
    private final LogN log2;
    private final LogN log3;
    private final LogN log10;

    public SystemFunction(Sin sin, Cos cos, Tan tan, Cot cot, Sec sec, Csc csc,
                          Ln ln, LogN log2, LogN log3, LogN log10) {
        this.sin = sin;
        this.cos = cos;
        this.tan = tan;
        this.cot = cot;
        this.sec = sec;
        this.csc = csc;
        this.ln = ln;
        this.log2 = log2;
        this.log3 = log3;
        this.log10 = log10;
    }

    public double calculate(double x, double eps) {
        if (x <= 0) {
            return trigBranch(x, eps);
        } else {
            return logBranch(x, eps);
        }
    }

    private double trigBranch(double x, double eps) {
        double sinVal = sin.calculate(x, eps);
        double cosVal = cos.calculate(x, eps);
        double tanVal = tan.calculate(x, eps);
        double cotVal = cot.calculate(x, eps);
        double secVal = sec.calculate(x, eps);
        double cscVal = csc.calculate(x, eps);

        double result = cosVal * cscVal;
        result = result + secVal;
        result = result / sinVal;
        result = result + sinVal;
        result = result + (cotVal - cotVal);
        result = result / (sinVal + sinVal);
        result = result + (tanVal - (cosVal + ((cotVal * sinVal) * tanVal)));
        result = result - ((cscVal + cosVal) * sinVal);

        return result;
    }

    private double logBranch(double x, double eps) {
        double lnVal = ln.calculate(x, eps);
        double log2Val = log2.calculate(x, eps);
        double log3Val = log3.calculate(x, eps);
        double log10Val = log10.calculate(x, eps);

        double ratio = log2Val / log2Val;
        double pow3 = ratio * ratio * ratio;

        double first = ((((lnVal - log2Val) - lnVal) - log2Val)
                - (pow3 + log2Val));

        double second = ((((log3Val + log2Val) / lnVal) / lnVal)
                - (lnVal / (log3Val * log10Val)));

        return first - second;
    }
}
