package pr01.figures;

// Площадь зависит от произведения сторон, а периметр — от их суммы.
public class Rectangle extends Shape {
    protected double width;
    protected double length;

    public Rectangle() { this(1, 1); }
    public Rectangle(double width, double length) { this(width, length, "blue", false); }

    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = dimension(width);
        this.length = dimension(length);
    }

    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = dimension(width); }
    public double getLength() { return length; }
    public void setLength(double length) { this.length = dimension(length); }

    @Override
    public String getType() { return "Rectangle"; }
    @Override
    public double getArea() { return width * length; }
    @Override
    public double getPerimeter() { return 2 * (width + length); }

    @Override
    public String toString() {
        return getType() + "[width=" + width + ", length=" + length + ", " + super.toString() + "]";
    }
}
