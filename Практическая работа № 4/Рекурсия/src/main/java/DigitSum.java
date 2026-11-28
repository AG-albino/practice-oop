final class DigitSum {
    // Остаток от деления на 10 даёт последнюю цифру.
    static int sumDigits(long n) {
        return n < 10 ? (int) n : (int) (n % 10) + sumDigits(n / 10);
    }
}
