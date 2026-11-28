import java.nio.file.Path;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class GraphicsDemo {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите один режим: football, shapes, image или animation.");
            return;
        }

        // Компоненты Swing создаются в потоке обработки событий.
        SwingUtilities.invokeLater(() -> {
            try {
                JFrame frame = new JFrame();
                JPanel content;
                switch (args[0]) {
                    case "football" -> {
                        frame.setTitle("AC Milan — Real Madrid");
                        content = new GraphicsExamples.Scoreboard();
                    }
                    case "shapes" -> {
                        frame.setTitle("Случайные фигуры");
                        Random random = args.length == 2 ? new Random(Long.parseLong(args[1])) : new Random();
                        content = new GraphicsExamples.ShapesPanel(random);
                    }
                    case "image" -> {
                        if (args.length != 2) {
                            throw new IllegalArgumentException("Укажите путь к изображению.");
                        }
                        frame.setTitle("Просмотр изображения");
                        content = GraphicsExamples.imagePanel(Path.of(args[1]));
                    }
                    case "animation" -> {
                        frame.setTitle("Покадровая анимация");
                        content = new GraphicsExamples.AnimationPanel(
                                GraphicsExamples.readImage(Path.of("assets", "sprite.png")), 8);
                    }
                    default -> throw new IllegalArgumentException("Неизвестный режим: " + args[0]);
                }
                frame.setContentPane(content);
                frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(null, exception.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
