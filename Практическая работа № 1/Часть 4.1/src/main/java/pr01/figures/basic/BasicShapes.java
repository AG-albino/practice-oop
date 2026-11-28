package pr01.figures.basic;

import java.util.Locale;

// Здесь базовый класс можно создать. Конкретные фигуры переопределяют его методы.
public class BasicShapes {
    static class Shape {
        public String getType() { return "Shape"; }
        public double getArea() { return 0; }
        public double getPerimeter() { return 0; }

        @Override
        public String toString() { return getType(); }
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(double radius) { this.radius = radius; }
        @Override
        public String getType() { return "Circle"; }
        @Override
        public double getArea() { return Math.PI * radius * radius; }
        @Override
        public double getPerimeter() { return 2 * Math.PI * radius; }
        @Override
        public String toString() { return getType() + ", радиус " + radius; }
    }

    static class Rectangle extends Shape {
        private final double width;
        private final double length;

        Rectangle(double width, double length) {
            this.width = width;
            this.length = length;
        }

        @Override
        public String getType() { return "Rectangle"; }
        @Override
        public double getArea() { return width * length; }
        @Override
        public double getPerimeter() { return 2 * (width + length); }
        @Override
        public String toString() {
            return getType() + ", ширина " + width + ", длина " + length;
        }
    }

    static class Square extends Rectangle {
        private final double side;

        Square(double side) {
            super(side, side);
            this.side = side;
        }

        @Override
        public String getType() { return "Square"; }
        @Override
        public double getArea() { return super.getArea(); }
        @Override
        public double getPerimeter() { return super.getPerimeter(); }
        @Override
        public String toString() { return getType() + ", сторона " + side; }
    }

    public static void main(String[] args) {
        // Вызов метода у элемента массива использует реализацию фактического класса.
        Shape[] shapes = { new Shape(), new Circle(2), new Rectangle(3, 4), new Square(4) };
        for (Shape shape : shapes) {
            System.out.printf(Locale.ROOT, "%s | %s | S=%.2f, P=%.2f%n",
                    shape.getType(), shape, shape.getArea(), shape.getPerimeter());
        }
    }
}
