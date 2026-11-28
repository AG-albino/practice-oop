import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class EventsDemo {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Укажите один режим: calculator, countries, editor или keypad.");
            return;
        }
        SwingUtilities.invokeLater(() -> showWindow(args[0]));
    }

    private static void showWindow(String mode) {
        JFrame frame = new JFrame();
        JPanel content;
        switch (mode) {
            case "calculator" -> {
                frame.setTitle("Калькулятор двух чисел");
                content = new InteractiveExamples.TwoNumberCalculator();
            }
            case "countries" -> {
                frame.setTitle("Страны");
                content = new InteractiveExamples.CountryPanel();
            }
            case "editor" -> {
                frame.setTitle("Текстовый редактор");
                InteractiveExamples.Editor editor = new InteractiveExamples.Editor(frame::dispose);
                frame.setJMenuBar(editor.menus);
                content = editor;
            }
            case "keypad" -> {
                frame.setTitle("Калькулятор");
                content = new InteractiveExamples.KeypadCalculator();
            }
            default -> {
                System.out.println("Неизвестный режим: " + mode);
                return;
            }
        }

        // Каждое окно показывает свой пример и закрывается независимо от остальных.
        frame.setContentPane(content);
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
