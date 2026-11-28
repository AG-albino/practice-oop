// Радиус свой у каждого круга, а статический счётчик объектов общий для всего класса.
public final class Circle {
    private static int numberOfObjects;
    private double radius;

    public Circle() {
        this(1);
    }

    public Circle(double radius) {
        setRadius(radius);
        numberOfObjects++;
    }

    public static int getNumberOfObjects() {
        return numberOfObjects;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть конечным и неотрицательным.");
        }
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}
