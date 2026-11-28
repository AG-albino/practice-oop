package pr01.figures;

// Круг дополняет общие свойства фигуры радиусом и вычисляет характеристики по нему.
public class Circle extends Shape {
    private double radius;

    public Circle() { this(1); }
    public Circle(double radius) { this(radius, "blue", false); }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        setRadius(radius);
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = dimension(radius); }

    @Override
    public String getType() { return "Circle"; }
    @Override
    public double getArea() { return Math.PI * radius * radius; }
    @Override
    public double getPerimeter() { return 2 * Math.PI * radius; }

    @Override
    public String toString() {
        return getType() + "[radius=" + radius + ", " + super.toString() + "]";
    }
}
