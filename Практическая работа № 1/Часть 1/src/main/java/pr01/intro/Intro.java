package pr01.intro;

import java.math.BigInteger;
import java.util.Locale;
import java.util.Scanner;

// Команда в args[0] определяет, какое упражнение запустится.
public class Intro {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Команды: array, input, args, harmonic, factorial");
            return;
        }
        try {
            switch (args[0]) {
                case "array":
                    sumAndAverage();
                    break;
                case "input":
                    try (Scanner input = new Scanner(System.in, "UTF-8")) {
                        readArray(input);
                    }
                    break;
                case "args":
                    for (int i = 1; i < args.length; i++) {
                        System.out.printf("Аргумент %d: %s%n", i, args[i]);
                    }
                    break;
                case "harmonic":
                    for (int i = 1; i <= 10; i++) {
                        System.out.printf(Locale.ROOT, "1/%d = %.4f%n", i, 1.0 / i);
                    }
                    break;
                case "factorial":
                    if (args.length != 2) {
                        throw new IllegalArgumentException("Укажите целое неотрицательное число.");
                    }
                    int number = Integer.parseInt(args[1]);
                    System.out.printf("%d! = %s%n", number, factorial(number));
                    break;
                default:
                    throw new IllegalArgumentException("Неизвестная команда: " + args[0]);
            }
        } catch (IllegalArgumentException ex) {
            System.err.println("Ошибка: " + ex.getMessage());
            System.exit(1);
        }
    }

    private static void sumAndAverage() {
        int[] numbers = { 2, 4, 7, 9, 13 };
        long sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        // Приведение суммы к double позволяет получить среднее с дробной частью.
        System.out.printf(Locale.ROOT, "Сумма = %d, среднее = %.2f%n",
                sum, (double) sum / numbers.length);
    }

    private static void readArray(Scanner input) {
        System.out.println("Введите размер массива и его целочисленные элементы:");
        int size = readInt(input);
        if (size <= 0) {
            throw new IllegalArgumentException("Размер массива должен быть положительным.");
        }

        int[] numbers = new int[size];
        int index = 0;
        do {
            numbers[index] = readInt(input);
            index++;
        } while (index < numbers.length);

        long sum = 0;
        // Начинаем с первого элемента, чтобы корректно обработать массивы из отрицательных чисел.
        int min = numbers[0];
        int max = numbers[0];
        index = 0;
        while (index < numbers.length) {
            int number = numbers[index++];
            sum += number;
            min = Math.min(min, number);
            max = Math.max(max, number);
        }
        System.out.printf("Сумма = %d, минимум = %d, максимум = %d%n", sum, min, max);
    }

    private static int readInt(Scanner input) {
        if (!input.hasNextInt()) {
            throw new IllegalArgumentException("Ожидалось целое число.");
        }
        return input.nextInt();
    }

    public static BigInteger factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Факториал определён для неотрицательных целых.");
        }
        // BigInteger хранит факториалы, которые уже не помещаются в long.
        BigInteger result = BigInteger.ONE;
        for (long factor = 2; factor <= number; factor++) {
            result = result.multiply(BigInteger.valueOf(factor));
        }
        return result;
    }
}
