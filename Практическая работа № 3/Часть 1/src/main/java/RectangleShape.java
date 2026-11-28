import java.awt.Color;
import java.awt.Graphics2D;

// Прямоугольник рисуется по заданной ширине и высоте.
final class RectangleShape extends Shape {
    private final int width;
    private final int height;

    RectangleShape(Color color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    protected void fill(Graphics2D graphics) {
        graphics.fillRect(x, y, width, height);
    }
}
