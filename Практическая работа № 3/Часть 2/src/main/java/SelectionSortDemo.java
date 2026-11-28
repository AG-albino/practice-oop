import java.util.Random;

// Проверяем время сортировки методом выбора.
final class SelectionSortDemo {
    static void run() {
        int[] numbers = new Random(42).ints(100_000).toArray();
        // Данные уже готовы. Измеряется только время сортировки.
        StopWatch stopwatch = new StopWatch();
        selectionSort(numbers);
        stopwatch.stop();

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i - 1] > numbers[i]) {
                throw new IllegalStateException("Нарушен порядок элементов.");
            }
        }
        System.out.printf("Метод выбора, элементов: %d%n", numbers.length);
        System.out.println("Массив упорядочен.");
        System.out.printf("Время сортировки: %d мс%n", stopwatch.getElapsedTime());
    }

    static void selectionSort(int[] values) {
        for (int start = 0; start + 1 < values.length; start++) {
            int min = start;
            for (int i = start + 1; i < values.length; i++) {
                if (values[i] < values[min]) {
                    min = i;
                }
            }
            int first = values[start];
            values[start] = values[min];
            values[min] = first;
        }
    }
}
