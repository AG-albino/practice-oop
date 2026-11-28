import java.util.Scanner;

// Каждый режим показывает один способ возникновения или обработки исключения.
public final class ExceptionDemo {
    private ExceptionDemo() {
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("ExceptionDemo <1-int|1-double|1-catch|2-raw|2|3|4|5-raw|5|"
                    + "6-raw|6|7-throws|7-catch|8>");
            return;
        }
        try (Scanner input = new Scanner(System.in)) {
            switch (args[0]) {
                case "1-int" -> DivisionExamples.integerDivision();
                case "1-double" -> System.out.println(2.0 / 0.0);
                case "1-catch" -> {
                    try {
                        DivisionExamples.integerDivision();
                    } catch (ArithmeticException exception) {
                        System.out.println("Attempted division by zero");
                    }
                }
                case "2-raw" -> DivisionExamples.readAndDivide(input);
                case "2" -> DivisionExamples.withSpecificHandlers(input);
                case "3" -> DivisionExamples.withGeneralHandler(input);
                case "4" -> {
                    try {
                        DivisionExamples.withSpecificHandlers(input);
                    } finally {
                        System.out.println("finally: обработка ввода завершена.");
                    }
                }
                case "5-raw" -> ThrowsDemo.getDetails(null);
                case "5" -> showLocalHandler();
                case "6-raw" -> {
                    ThrowsDemo.printMessage("MIREA");
                    ThrowsDemo.printMessage(null);
                }
                case "6" -> showCallerHandler();
                case "7-throws" -> {
                    try {
                        KeyInput.getKey(input);
                    } catch (InvalidKeyException exception) {
                        System.out.println("main: " + exception.getMessage());
                    }
                }
                case "7-catch" -> KeyInput.getKeyWithHandler(input);
                case "8" -> KeyInput.getKeyWithRetry(input);
                default -> throw new IllegalArgumentException("Неизвестный режим: " + args[0]);
            }
        }
    }

    private static void showLocalHandler() {
        System.out.println(ThrowsDemo.getDetailsWithHandler("MIREA"));
        System.out.println(ThrowsDemo.getDetailsWithHandler(null));
    }

    private static void showCallerHandler() {
        ThrowsDemo.printMessage("MIREA");
        try {
            ThrowsDemo.printMessage(null);
        } catch (NullPointerException exception) {
            System.out.println("Ключ отклонён: " + exception.getMessage());
        }
        System.out.println("Работа программы продолжена.");
    }
}
