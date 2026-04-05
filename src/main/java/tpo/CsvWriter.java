package src.main.java.tpo;

import java.io.File;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.function.BiFunction;

public class CsvWriter {
    public static void write(String filename, BiFunction<Double, Double, Double> function,
                             double from, double to, double step, double eps) {
        new File(filename).getParentFile().mkdirs();
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("X;Result");
            for (double x = from; x <= to + step / 2; x += step) {
                double result = function.apply(x, eps);
                writer.printf("%.10f;%.10f%n", x, result);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
