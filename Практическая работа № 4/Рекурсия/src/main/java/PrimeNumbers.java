import java.math.BigInteger;

// Проверяем, является ли число простым.
final class PrimeNumbers {
    private static final int[] BASES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37};

    static boolean isPrime(long n) {
        if (n < 2 || n % 2 == 0) {
            return n == 2;
        }
        // В проверке Миллера — Рабина число n − 1 делится на степень двойки.
        int powersOfTwo = Long.numberOfTrailingZeros(n - 1);
        return checkBase(n, (n - 1) >> powersOfTwo, powersOfTwo, 0);
    }

    private static boolean checkBase(long n, long odd, int steps, int index) {
        if (index == BASES.length || BASES[index] == n) {
            return true;
        }
        BigInteger modulus = BigInteger.valueOf(n);
        BigInteger value = BigInteger.valueOf(BASES[index]).modPow(BigInteger.valueOf(odd), modulus);
        return (value.equals(BigInteger.ONE) || reachesMinusOne(value, modulus, steps))
                && checkBase(n, odd, steps, index + 1);
    }

    private static boolean reachesMinusOne(BigInteger value, BigInteger modulus, int steps) {
        return value.equals(modulus.subtract(BigInteger.ONE))
                || (steps > 1 && reachesMinusOne(value.multiply(value).mod(modulus), modulus, steps - 1));
    }
}
