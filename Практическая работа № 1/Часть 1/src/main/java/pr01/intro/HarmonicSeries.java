package pr01.intro;

import java.util.Locale;

public class HarmonicSeries {
    public static void main(String[] args) {
        // 1.0 / n даёт дробное значение, в отличие от деления целых чисел.
        for (int n = 1; n <= 10; n++) {
            System.out.printf(Locale.ROOT, "1/%d = %.4f%n", n, 1.0 / n);
        }
    }
}
