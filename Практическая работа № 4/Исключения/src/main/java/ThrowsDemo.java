import java.util.Scanner;

// Примеры сравнивают обработку внутри метода и передачу ошибки вызывающему коду.
final class ThrowsDemo {
    private ThrowsDemo() {
    }

    static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null Key in getDetails");
        }
        return "data for " + key;
    }

    static String getDetailsWithHandler(String key) {
        try {
            return getDetails(key);
        } catch (NullPointerException exception) {
            return "Внутри getDetails: " + exception.getMessage();
        }
    }

    static void printMessage(String key) {
        System.out.println(getDetails(key));
    }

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
        return getDetails(key);
    }
}

// Собственный тип исключения отделяет ошибку ключа от остальных ошибок.
final class InvalidKeyException extends Exception {
    InvalidKeyException(String message) {
        super(message);
    }
}
