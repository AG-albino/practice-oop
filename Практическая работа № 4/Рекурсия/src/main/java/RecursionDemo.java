import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class RecursionDemo {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Укажите номер задачи от 4 до 8.");
            return;
        }
        Scanner input = new Scanner(System.in);
        switch (args[0]) {
            case "4" -> System.out.println(countNumbers(input.nextInt(), input.nextInt()));
            case "5" -> System.out.println(sumDigits(input.nextLong()));
            case "6" -> System.out.println(NumberTheory.isPrime(input.nextLong()) ? "YES" : "NO");
            case "7" -> {
                NumberTheory.printFactors(input.nextLong());
                System.out.println();
            }
            case "8" -> {
                String word = input.next();
                System.out.println(isPalindrome(word, 0, word.length() - 1) ? "YES" : "NO");
            }
            default -> System.out.println("Укажите номер задачи от 4 до 8.");
        }
    }

    static BigInteger countNumbers(int length, int sum) {
        if (length < 1 || sum < 1 || sum > 9L * length) {
            return BigInteger.ZERO;
        }
        return countDigits(length, sum, 1, new HashMap<>());
    }

    private static BigInteger countDigits(int length, int sum, int firstDigit,
                                          Map<String, BigInteger> saved) {
        if (sum < 0 || sum > 9L * length) {
            return BigInteger.ZERO;
        }
        if (length == 0) {
            return BigInteger.ONE;
        }
        if (sum == 0 || sum == 9L * length) {
            return BigInteger.ONE;
        }
        // Одинаковый остаток суммы для того же числа позиций считаем один раз.
        String key = length + ":" + sum;
        if (firstDigit == 0 && saved.containsKey(key)) {
            return saved.get(key);
        }
        BigInteger total = BigInteger.ZERO;
        for (int digit = firstDigit; digit <= Math.min(9, sum); digit++) {
            total = total.add(countDigits(length - 1, sum - digit, 0, saved));
        }
        if (firstDigit == 0) {
            saved.put(key, total);
        }
        return total;
    }

    // Остаток от деления на 10 даёт последнюю цифру.
    static int sumDigits(long n) {
        return n < 10 ? (int) n : (int) (n % 10) + sumDigits(n / 10);
    }

    private static boolean isPalindrome(String word, int left, int right) {
        if (left >= right) {
            return true;
        }
        return word.charAt(left) == word.charAt(right)
                && isPalindrome(word, left + 1, right - 1);
    }
}
