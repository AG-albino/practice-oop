import java.util.Scanner;

// Примеры деления на ноль и обработки неверного ввода.
final class DivisionExamples {
    static void integerDivision() {
        // Деление целого на ноль проверяется во время выполнения и вызывает ArithmeticException.
        int zero = 0;
        System.out.println(2 / zero);
    }

    static void readAndDivide(Scanner input) {
        System.out.println("Enter an integer");
        int value = Integer.parseInt(input.next());
        System.out.println(2 / value);
    }

    // Разные catch позволяют отличить ошибку формата числа от деления на ноль.
    static void withSpecificHandlers(Scanner input) {
        try {
            readAndDivide(input);
        } catch (NumberFormatException exception) {
            System.out.println("NumberFormatException: введите целое число.");
        } catch (ArithmeticException exception) {
            System.out.println("ArithmeticException: деление на ноль.");
        }
    }

    // Общий catch получает любой подтип Exception. Его точный класс можно узнать через getClass.
    static void withGeneralHandler(Scanner input) {
        try {
            readAndDivide(input);
        } catch (Exception exception) {
            System.out.println("Exception: " + exception.getClass().getSimpleName());
        }
    }
}
