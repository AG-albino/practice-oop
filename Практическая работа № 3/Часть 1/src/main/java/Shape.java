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
