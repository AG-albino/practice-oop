import java.util.Scanner;

// Обрабатываем пустой ключ и при необходимости повторяем ввод.
final class KeyInput {
    // Проверяемое исключение объявлено в throws, поэтому вызывающий код должен учесть его.
    static void getKey(Scanner input) throws InvalidKeyException {
        System.out.println("Введите ключ:");
        printDetails(input.nextLine());
    }

    static void getKeyWithHandler(Scanner input) {
        try {
            getKey(input);
        } catch (InvalidKeyException exception) {
            System.out.println("getKey: " + exception.getMessage());
        }
    }

    // Повторяем запрос после ошибки. Чтение целой строки позволяет обнаружить пустой ввод.
    static void getKeyWithRetry(Scanner input) {
        for (int attempt = 1; attempt <= 2; attempt++) {
            System.out.println("Введите ключ:");
            if (!input.hasNextLine()) {
                System.out.println("Ввод завершён.");
                return;
            }
            try {
                printDetails(input.nextLine());
                return;
            } catch (InvalidKeyException exception) {
                System.out.println("Ошибка: " + exception.getMessage());
                System.out.println(attempt == 1 ? "Повторите ввод." : "Попытки исчерпаны.");
            }
        }
    }

    private static void printDetails(String key) throws InvalidKeyException {
        System.out.println(checkedDetails(key));
    }

    private static String checkedDetails(String key) throws InvalidKeyException {
        if (key.isEmpty()) {
            throw new InvalidKeyException("Ключ пуст.");
        }
        return ThrowsDemo.getDetails(key);
    }
}
