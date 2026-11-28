import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;
import javax.swing.text.DefaultEditorKit;

// Панели ниже реагируют на действия пользователя через обработчики Swing.
final class InteractiveExamples {
    private InteractiveExamples() {
    }

    static final class TwoNumberCalculator extends JPanel {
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
                result.setText("Результат: " + format(apply(left, right, operation)));
            } catch (NumberFormatException exception) {
                result.setText("Введите два числа.");
            } catch (ArithmeticException exception) {
                result.setText("Деление на ноль.");
            }
        }
    }

    static final class CountryPanel extends JPanel {
        private static final String[] COUNTRIES = {"Australia", "China", "England", "Russia"};
        private static final String[] FACTS = {
                "Австралия. Столица — Канберра.",
                "Китай. Столица — Пекин.",
                "Англия. Столица — Лондон.",
                "Россия. Столица — Москва."
        };
        final JComboBox<String> countries = new JComboBox<>(COUNTRIES);
        final JLabel fact = new JLabel(FACTS[0]);

        CountryPanel() {
            super(new BorderLayout(8, 12));
            setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
            add(countries, BorderLayout.NORTH);
            add(fact, BorderLayout.CENTER);
            // Индекс выбранной страны указывает на соответствующую подпись в FACTS.
            countries.addActionListener(event -> fact.setText(FACTS[countries.getSelectedIndex()]));
        }
    }

    static final class Editor extends JPanel {
        final JTextArea text = new JTextArea(8, 32);
        final JButton save = new JButton("Сохранить");
        final JButton clear = new JButton("Очистить");
        final JMenuBar menus = new JMenuBar();

        Editor(Runnable closeWindow) {
            super(new BorderLayout(8, 8));
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            text.setLineWrap(true);
            text.setWrapStyleWord(true);

            JMenu file = new JMenu("Файл");
            JMenuItem saveItem = new JMenuItem("Сохранить");
            saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
            saveItem.addActionListener(event -> chooseFile());
            JMenuItem exit = new JMenuItem("Выйти");
            exit.addActionListener(event -> closeWindow.run());
            file.add(saveItem);
            file.addSeparator();
            file.add(exit);

            JMenu edit = new JMenu("Правка");
            addEditAction(edit, DefaultEditorKit.copyAction, "Копировать", KeyEvent.VK_C);
            addEditAction(edit, DefaultEditorKit.cutAction, "Вырезать", KeyEvent.VK_X);
            addEditAction(edit, DefaultEditorKit.pasteAction, "Вставить", KeyEvent.VK_V);

            JMenu help = new JMenu("Справка");
            JMenuItem about = new JMenuItem("О программе");
            about.addActionListener(event -> JOptionPane.showMessageDialog(this,
                    "Редактор сохраняет текст в файл UTF-8. Для Правки выделите текст.",
                    "Справка", JOptionPane.INFORMATION_MESSAGE));
            help.add(about);

            menus.add(file);
            menus.add(edit);
            menus.add(help);
            save.addActionListener(event -> chooseFile());
            clear.addActionListener(event -> text.setText(""));
            JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
            buttons.add(save);
            buttons.add(clear);
            add(buttons, BorderLayout.NORTH);
            add(new JScrollPane(text), BorderLayout.CENTER);
        }

        private void addEditAction(JMenu menu, String name, String label, int key) {
            JMenuItem item = new JMenuItem(label);
            item.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));
            item.addActionListener(event -> text.getActionMap().get(name)
                    .actionPerformed(new ActionEvent(text, ActionEvent.ACTION_PERFORMED, name)));
            menu.add(item);
        }

        // Диалог получает путь файла, а при замене существующего файла запрашивает подтверждение.
        private void chooseFile() {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }
            Path path = chooser.getSelectedFile().toPath();
            if (Files.exists(path) && JOptionPane.showConfirmDialog(this,
                    "Заменить существующий файл?", "Сохранение", JOptionPane.YES_NO_OPTION)
                    != JOptionPane.YES_OPTION) {
                return;
            }
            try {
                saveTo(path);
            } catch (IOException exception) {
                JOptionPane.showMessageDialog(this, exception.getMessage(),
                        "Ошибка сохранения", JOptionPane.ERROR_MESSAGE);
            }
        }

        void saveTo(Path path) throws IOException {
            Files.writeString(path, text.getText());
        }
    }

    static final class KeypadCalculator extends JPanel {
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
                    value = apply(left, value, operation);
                    display.setText(format(value));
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

    private static BigDecimal apply(BigDecimal left, BigDecimal right, String operation) {
        return switch (operation) {
            case "+" -> left.add(right);
            case "-" -> left.subtract(right);
            case "*" -> left.multiply(right);
            case "/" -> left.divide(right, MathContext.DECIMAL64);
            default -> throw new IllegalArgumentException("Неизвестная операция: " + operation);
        };
    }

    private static String format(BigDecimal number) {
        return number.stripTrailingZeros().toPlainString();
    }
}
