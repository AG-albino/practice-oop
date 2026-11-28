import java.math.BigDecimal;
import java.math.MathContext;

// Общие операции для обоих калькуляторов.
final class CalculatorMath {
    static BigDecimal apply(BigDecimal left, BigDecimal right, String operation) {
        return switch (operation) {
            case "+" -> left.add(right);
            case "-" -> left.subtract(right);
            case "*" -> left.multiply(right);
            case "/" -> left.divide(right, MathContext.DECIMAL64);
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operation);
        };
    }

    static String format(BigDecimal number) {
        return number.stripTrailingZeros().toPlainString();
    }
}
