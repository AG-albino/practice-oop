import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import javax.swing.*;

// Клавиши вводят числа и выбирают операцию.
final class KeypadCalculator extends JPanel {
    final JTextField display = new JTextField("0", 15);
    final JPanel keys = new JPanel(new GridLayout(4, 4, 7, 7));
    private BigDecimal left;
    private String operation;
    // Этот флаг показывает, должна ли следующая цифра начать новое число.
    private boolean newEntry = true;

    KeypadCalculator() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setFont(display.getFont().deriveFont(22f));
        add(display, BorderLayout.NORTH);
        for (String key : "7 8 9 / 4 5 6 * 1 2 3 - 0 . = +".split(" ")) {
            JButton button = new JButton(key);
            button.addActionListener(event -> press(event.getActionCommand()));
            keys.add(button);
        }
        add(keys, BorderLayout.CENTER);
        getInputMap(WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "clear");
        getActionMap().put("clear", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                reset("0");
            }
        });
    }

    private void press(String key) {
        if (key.equals(".") || Character.isDigit(key.charAt(0))) {
            String current = newEntry ? "0" : display.getText();
            if (key.equals(".")) {
                if (!current.contains(".")) {
                    display.setText(current + ".");
                }
            } else {
                display.setText(current.equals("0") ? key : current + key);
            }
            newEntry = false;
            return;
        }
        if (display.getText().equals("Ошибка")) {
            return;
        }
        BigDecimal value = new BigDecimal(display.getText());
        try {
            // Когда введён второй операнд, можно выполнить сохранённую операцию.
            if (operation != null && !newEntry) {
                value = CalculatorMath.apply(left, value, operation);
                display.setText(CalculatorMath.format(value));
            }
            left = value;
            operation = key.equals("=") ? null : key;
            newEntry = true;
        } catch (ArithmeticException exception) {
            reset("Ошибка");
        }
    }

    private void reset(String message) {
        display.setText(message);
        left = null;
        operation = null;
        newEntry = true;
    }
}
