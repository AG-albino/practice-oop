import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import javax.swing.*;

// Кнопка выбирает действие над двумя числами.
final class TwoNumberCalculator extends JPanel {
    final JTextField first = new JTextField(12);
    final JTextField second = new JTextField(12);
    final JLabel result = new JLabel("Результат", JLabel.CENTER);
    final JButton[] buttons = new JButton[4];

    TwoNumberCalculator() {
        super(new BorderLayout(8, 10));
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        JPanel inputs = new JPanel(new GridLayout(2, 2, 8, 6));
        inputs.add(new JLabel("Первое число"));
        inputs.add(first);
        inputs.add(new JLabel("Второе число"));
        inputs.add(second);
        JPanel operations = new JPanel(new GridLayout(1, 4, 6, 0));
        String[] signs = {"+", "-", "*", "/"};
        for (int i = 0; i < buttons.length; i++) {
            JButton button = new JButton(signs[i]);
            buttons[i] = button;
            // Анонимный обработчик передаёт знак нажатой кнопки методу calculate.
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent event) {
                    calculate(event.getActionCommand());
                }
            });
            operations.add(button);
        }
        add(inputs, BorderLayout.NORTH);
        add(operations, BorderLayout.CENTER);
        add(result, BorderLayout.SOUTH);
    }

    private void calculate(String operation) {
        try {
            BigDecimal left = new BigDecimal(first.getText().strip().replace(',', '.'));
            BigDecimal right = new BigDecimal(second.getText().strip().replace(',', '.'));
            result.setText("Результат: " + CalculatorMath.format(CalculatorMath.apply(left, right, operation)));
        } catch (NumberFormatException exception) {
            result.setText("Введите два числа.");
        } catch (ArithmeticException exception) {
            result.setText("Деление на ноль.");
        }
    }
}
