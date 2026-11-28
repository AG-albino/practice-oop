import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

// Считаем числа заданной длины с указанной суммой цифр.
final class DigitCount {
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
}
