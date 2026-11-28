package pr01.intro;

import java.util.Locale;

public class SumAndAverage {
    public static void main(String[] args) {
        int[] numbers = {2, 4, 7, 9, 13};
        long sum = 0;
        for (int number : numbers) {
            sum += number;
        }

        // Преобразуем сумму в double, чтобы не потерять дробную часть.
        double average = (double) sum / numbers.length;
        System.out.printf(Locale.ROOT, "Сумма = %d, среднее = %.2f%n", sum, average);
    }
}
