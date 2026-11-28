import java.awt.Color;
import java.awt.Graphics2D;

// Овал занимает прямоугольную область заданного размера.
final class OvalShape extends Shape {
    private final int width;
    private final int height;

    OvalShape(Color color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    protected void fill(Graphics2D graphics) {
        graphics.fillOval(x, y, width, height);
    }
}
