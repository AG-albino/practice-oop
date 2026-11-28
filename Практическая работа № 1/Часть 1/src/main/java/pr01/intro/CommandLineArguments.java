package pr01.intro;

public class CommandLineArguments {
    public static void main(String[] args) {
        // В args лежат значения, переданные после имени класса.
        for (int i = 0; i < args.length; i++) {
            System.out.printf("Аргумент %d: %s%n", i + 1, args[i]);
        }
    }
}
