import java.math.BigInteger;

class NumberTheory {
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

    static void printFactors(long n) {
        if (n < 2) {
            throw new IllegalArgumentException("Введите n > 1.");
        }
        if (isPrime(n)) {
            System.out.print(n);
            return;
        }
        long divisor = n % 2 == 0 ? 2 : firstDivisor(n, 0, ((long) Math.sqrt(n) - 3) / 2);
        System.out.print(divisor + " ");
        printFactors(n / divisor);
    }

    // Проверяем нечётные делители 3, 5, 7… слева направо. Деление диапазона ограничивает глубину стека.
    private static long firstDivisor(long n, long left, long right) {
        if (left == right) {
            long divisor = 2 * left + 3;
            return n % divisor == 0 ? divisor : 0;
        }
        long middle = (left + right) / 2;
        long divisor = firstDivisor(n, left, middle);
        return divisor != 0 ? divisor : firstDivisor(n, middle + 1, right);
    }
}
