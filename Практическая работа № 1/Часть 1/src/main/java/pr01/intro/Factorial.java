package pr01.intro;

import java.math.BigInteger;

public class Factorial {
    public static void main(String[] args) {
        try {
            if (args.length != 1) {
                throw new IllegalArgumentException("Укажите целое неотрицательное число.");
            }
            int number = Integer.parseInt(args[0]);
            System.out.printf("%d! = %s%n", number, factorial(number));
        } catch (IllegalArgumentException exception) {
            System.err.println("Ошибка: " + exception.getMessage());
            System.exit(1);
        }
    }

    static BigInteger factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Факториал определён для неотрицательных целых.");
        }

        // BigInteger позволяет вычислить факториал, даже если он не помещается в long.
        BigInteger result = BigInteger.ONE;
        for (long factor = 2; factor <= number; factor++) {
            result = result.multiply(BigInteger.valueOf(factor));
        }
        return result;
    }
}
