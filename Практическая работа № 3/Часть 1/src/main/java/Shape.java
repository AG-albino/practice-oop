import java.awt.Color;
import java.awt.Graphics2D;

// Базовый класс задаёт цвет и позицию. Способ рисования зависит от конкретного подкласса.
public abstract class Shape {
    private final Color color;
    protected final int x;
    protected final int y;

    protected Shape(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public final void draw(Graphics2D graphics) {
        graphics.setColor(color);
        fill(graphics);
    }

    protected abstract void fill(Graphics2D graphics);
}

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
