import java.util.Scanner;

public class RecursionDemo {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Укажите номер задачи от 4 до 8.");
            return;
        }
        Scanner input = new Scanner(System.in);
        switch (args[0]) {
            case "4" -> System.out.println(DigitCount.countNumbers(input.nextInt(), input.nextInt()));
            case "5" -> System.out.println(DigitSum.sumDigits(input.nextLong()));
            case "6" -> System.out.println(PrimeNumbers.isPrime(input.nextLong()) ? "YES" : "NO");
            case "7" -> {
                PrimeFactors.printFactors(input.nextLong());
                System.out.println();
            }
            case "8" -> {
                String word = input.next();
                System.out.println(Palindrome.isPalindrome(word, 0, word.length() - 1) ? "YES" : "NO");
            }
            default -> System.out.println("Укажите номер задачи от 4 до 8.");
        }
    }
}
