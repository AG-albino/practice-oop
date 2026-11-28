import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

// Здесь собраны четыре примера работы с графикой Swing.
final class GraphicsExamples {
    private GraphicsExamples() {
    }

    static JPanel imagePanel(Path path) throws IOException {
        BufferedImage image = readImage(path);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JScrollPane(new JLabel(new ImageIcon(image))), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(
                Math.min(760, image.getWidth() + 26), Math.min(500, image.getHeight() + 26)));
        return panel;
    }

    static BufferedImage readImage(Path path) throws IOException {
        BufferedImage image = ImageIO.read(path.toFile());
        if (image == null) {
            throw new IOException("Не удалось распознать формат изображения: " + path);
        }
        return image;
    }

    static final class Scoreboard extends JPanel {
        final JButton milanButton = new JButton("AC Milan");
        final JButton madridButton = new JButton("Real Madrid");
        final JLabel result = new JLabel("Result: 0 X 0", JLabel.CENTER);
        final JLabel lastScorer = new JLabel("Last Scorer: N/A", JLabel.CENTER);
        final JLabel winner = new JLabel("Winner: DRAW", JLabel.CENTER);
        private int milan;
        private int madrid;

        Scoreboard() {
            super(new BorderLayout(10, 12));
            setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
            JPanel controls = new JPanel(new GridLayout(1, 2, 8, 0));
            controls.add(milanButton);
            controls.add(madridButton);
            JPanel labels = new JPanel(new GridLayout(3, 1, 0, 5));
            labels.add(result);
            labels.add(lastScorer);
            labels.add(winner);
            add(controls, BorderLayout.NORTH);
            add(labels, BorderLayout.CENTER);
            milanButton.addActionListener(event -> goal(true));
            madridButton.addActionListener(event -> goal(false));
            setPreferredSize(new Dimension(330, 150));
        }

        // Нажатие кнопки меняет счёт одной команды и обновляет три подписи.
        private void goal(boolean byMilan) {
            if (byMilan) {
                milan++;
            } else {
                madrid++;
            }
            result.setText("Result: " + milan + " X " + madrid);
            lastScorer.setText("Last Scorer: " + (byMilan ? "AC Milan" : "Real Madrid"));
            String leader = milan > madrid ? "AC Milan" : "Real Madrid";
            winner.setText("Winner: " + (milan == madrid ? "DRAW" : leader));
        }
    }

    static final class ShapesPanel extends JPanel {
        private static final int WIDTH = 600;
        private static final int HEIGHT = 380;
        final Shape[] shapes = new Shape[20];

        ShapesPanel(Random random) {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(WIDTH, HEIGHT));
            // Тип, цвет и положение фигуры выбираются один раз при создании панели.
            for (int i = 0; i < shapes.length; i++) {
                int width = 35 + random.nextInt(61);
                int height = 35 + random.nextInt(61);
                int x = random.nextInt(WIDTH - width + 1);
                int y = random.nextInt(HEIGHT - height + 1);
                Color color = Color.getHSBColor(random.nextFloat(), 0.75f,
                        0.65f + random.nextFloat() * 0.3f);
                shapes[i] = switch (random.nextInt(3)) {
                    case 0 -> new OvalShape(color, x, y, width, height);
                    case 1 -> new RectangleShape(color, x, y, width, height);
                    default -> new TriangleShape(color, x, y, width, height);
                };
            }
        }

        @Override
        protected void paintComponent(Graphics componentGraphics) {
            super.paintComponent(componentGraphics);
            Graphics2D graphics = (Graphics2D) componentGraphics.create();
            graphics.scale(getWidth() / (double) WIDTH, getHeight() / (double) HEIGHT);
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            for (Shape shape : shapes) {
                shape.draw(graphics);
            }
            graphics.dispose();
        }
    }

    static final class AnimationPanel extends JPanel {
        private final BufferedImage sheet;
        private final int frameCount;
        private final int frameWidth;
        private final Timer timer;
        int frame;

        AnimationPanel(BufferedImage sheet, int frameCount) {
            if (frameCount < 2 || sheet.getWidth() % frameCount != 0) {
                throw new IllegalArgumentException(
                        "Ширина изображения должна делиться на число кадров (от 2).");
            }
            this.sheet = sheet;
            this.frameCount = frameCount;
            frameWidth = sheet.getWidth() / frameCount;
            setPreferredSize(new Dimension(frameWidth, sheet.getHeight()));
            timer = new Timer(125, event -> advance());
        }

        void advance() {
            // Остаток от деления возвращает анимацию к первому кадру после последнего.
            frame = (frame + 1) % frameCount;
            repaint();
        }

        @Override
        public void addNotify() {
            super.addNotify();
            timer.start();
        }

        @Override
        public void removeNotify() {
            timer.stop();
            super.removeNotify();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            int left = frame * frameWidth;
            graphics.drawImage(sheet, 0, 0, getWidth(), getHeight(),
                    left, 0, left + frameWidth, sheet.getHeight(), this);
        }
    }
}
