package src.main.java.tpo;

import src.main.java.tpo.log.Ln;
import src.main.java.tpo.log.LogN;
import src.main.java.tpo.trig.Cos;
import src.main.java.tpo.trig.Cot;
import src.main.java.tpo.trig.Csc;
import src.main.java.tpo.trig.Sec;
import src.main.java.tpo.trig.Sin;
import src.main.java.tpo.trig.Tan;

public class Main {
    public static void main(String[] args) {
        double eps = 1e-6;
        double step = 0.1;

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
        SystemFunction sf = new SystemFunction(sin, cos, tan, cot, sec, csc, ln, log2, log3, log10);

        CsvWriter.write("csv/system_function.csv", sf::calculate, -5, 5, step, eps);
        CsvWriter.write("csv/sin.csv", sin::calculate, -5, 5, step, eps);
        CsvWriter.write("csv/cos.csv", cos::calculate, -5, 5, step, eps);
        CsvWriter.write("csv/ln.csv", ln::calculate, 0.1, 5, step, eps);

        System.out.println("CSV files generated in csv/");
    }
}
