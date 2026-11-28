package pr01.intro;

import java.util.Scanner;

public class InputArray {
    public static void main(String[] args) {
        System.out.println("Введите размер массива и его целочисленные элементы:");
        try (Scanner input = new Scanner(System.in, "UTF-8")) {
            int size = readInt(input);
            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть положительным.");
            }

            int[] numbers = new int[size];
            int index = 0;
            do {
                numbers[index++] = readInt(input);
            } while (index < size);

            long sum = 0;
            // Начальные значения подходят и для массива из отрицательных чисел.
            int min = numbers[0];
            int max = numbers[0];
            index = 0;
            while (index < size) {
                int number = numbers[index++];
                sum += number;
                min = Math.min(min, number);
                max = Math.max(max, number);
            }
            System.out.printf("Сумма = %d, минимум = %d, максимум = %d%n", sum, min, max);
        } catch (IllegalArgumentException exception) {
            System.err.println("Ошибка: " + exception.getMessage());
            System.exit(1);
        }
    }

    private static int readInt(Scanner input) {
        if (!input.hasNextInt()) {
            throw new IllegalArgumentException("Ожидалось целое число.");
        }
        return input.nextInt();
    }
}
