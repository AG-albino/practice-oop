import java.util.Date;
import java.util.Locale;
import java.util.Random;

// Консольные примеры показывают статические поля, поиск в массиве и замер сортировки.
public final class ClassesDemo {
    private ClassesDemo() {
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("stopwatch")) {
            showStopwatch();
        } else if (args.length == 1 && args[0].equals("circles")) {
            showCircles();
        } else if (args.length == 0) {
            showCircles();
            showStopwatch();
        } else {
            System.err.println("Использование: ClassesDemo [circles|stopwatch]");
        }
    }

    private static void showCircles() {
        System.out.println("До создания кругов: " + Circle.getNumberOfObjects());
        Circle first = new Circle();
        System.out.println("После создания c1: " + Circle.getNumberOfObjects());
        Circle second = new Circle(5);
        first.setRadius(9);
        System.out.printf(Locale.ROOT, "c1 = %.1f, c2 = %.1f, число кругов: %d%n",
                first.getRadius(), second.getRadius(), Circle.getNumberOfObjects());
        Circle[] circles = {first, second, new Circle(3), new Circle(12), new Circle(7)};
        Circle max = largest(circles);
        System.out.printf(Locale.ROOT, "Максимум: радиус %.1f, площадь %.2f%n",
                max.getRadius(), max.getArea());
        // Новый массив ссылок заполнен null. Объект даты создаётся отдельно.
        Date[] dates = new Date[10];
        System.out.println("Начальное значение dates[0]: " + dates[0]);
        dates[0] = new Date(0);
        System.out.println("Значение dates[0] после инициализации: " + dates[0].toString());
        new C().method1();
        System.out.println("Результат Test.factorial(5): " + Test.factorial(5));
    }

    // Достаточно искать максимальный радиус, потому что площадь круга растёт вместе с ним.
    static Circle largest(Circle[] circles) {
        if (circles.length == 0) {
            throw new IllegalArgumentException("Массив должен содержать круги.");
        }
        Circle largest = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getRadius() > largest.getRadius()) {
                largest = circles[i];
            }
        }
        return largest;
    }

    static void showStopwatch() {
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

final class C {
    void method1() {
        method2();
    }

    static void method2() {
        Circle circle = new Circle();
        System.out.printf(Locale.ROOT, "Площадь круга из примера C: %.2f%n", circle.getArea());
    }
}

final class Test {
    private int count;

    public static void main(String[] args) {
        Test example = new Test();
        System.out.println(example.getCount());
        System.out.println(factorial(5));
    }

    public int getCount() {
        return count;
    }

    public static int factorial(int n) {
        int result = 1;
        for (int factor = 1; factor <= n; factor++) {
            result *= factor;
        }
        return result;
    }
}
