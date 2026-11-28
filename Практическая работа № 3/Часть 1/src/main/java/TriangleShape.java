import java.awt.Color;
import java.awt.Graphics2D;

// Вершины треугольника вычисляются от его левого верхнего угла.
final class TriangleShape extends Shape {
    private final int width;
    private final int height;

    TriangleShape(Color color, int x, int y, int width, int height) {
        super(color, x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    protected void fill(Graphics2D graphics) {
        int[] xs = {x, x + width / 2, x + width};
        int[] ys = {y + height, y, y + height};
        graphics.fillPolygon(xs, ys, 3);
    }
}
