import java.awt.*;
import java.util.Random;
import javax.swing.JPanel;

// Фигуры создаются случайно и рисуются на панели.
final class ShapesPanel extends JPanel {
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
