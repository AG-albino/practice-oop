package pr01.figures;

import java.util.Objects;

// Абстрактная фигура хранит общие свойства, а формулы площади и периметра задают подклассы.
public abstract class Shape {
    protected String color;
    protected boolean filled;

    public Shape() { this("blue", false); }

    public Shape(String color, boolean filled) {
        this.color = Objects.requireNonNull(color);
        this.filled = filled;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = Objects.requireNonNull(color); }
    public boolean isFilled() { return filled; }
    public void setFilled(boolean filled) { this.filled = filled; }

    public String getType() { return "Shape"; }
    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public String toString() {
        return "color=" + color + ", filled=" + filled;
    }

    protected static double dimension(double value) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new IllegalArgumentException("Размер должен быть положительным конечным числом.");
        }
        return value;
    }
}
