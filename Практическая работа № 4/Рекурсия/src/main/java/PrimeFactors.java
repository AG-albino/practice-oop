// Последовательно выводим простые множители числа.
final class PrimeFactors {
    static void printFactors(long n) {
        if (n < 2) {
            throw new IllegalArgumentException("Введите n > 1.");
        }
        if (PrimeNumbers.isPrime(n)) {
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
