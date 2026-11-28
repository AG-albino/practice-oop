package pr01.figures;

import java.util.Locale;

// В одной коллекции Shape можно хранить круги, прямоугольники и квадраты.
public class TestShapes {
    public static void main(String[] args) {
        Shape circleShape = new Circle(5.5, "RED", false);
        Shape rectangleShape = new Rectangle(1.0, 2.0, "RED", false);
        Shape squareShape = new Square(6.6);

        Shape[] shapes = { circleShape, rectangleShape, squareShape };
        for (Shape shape : shapes) {
            System.out.printf(Locale.ROOT, "%s | %s | S=%.2f, P=%.2f%n",
                    shape.getType(), shape, shape.getArea(), shape.getPerimeter());
        }

        Circle circle = (Circle) circleShape;
        Rectangle rectangle = (Rectangle) rectangleShape;
        Rectangle rectangleViewOfSquare = (Rectangle) squareShape;
        Square square = (Square) rectangleViewOfSquare;
        System.out.printf(Locale.ROOT, "Circle.getRadius() = %.1f, цвет = %s, заливка = %s%n",
                circle.getRadius(), circleShape.getColor(), circleShape.isFilled());
        System.out.printf(Locale.ROOT, "Rectangle.getLength() = %.1f%n", rectangle.getLength());
        System.out.printf(Locale.ROOT, "Square через Rectangle: длина = %.1f, через Square: сторона = %.1f%n",
                rectangleViewOfSquare.getLength(), square.getSide());

        rectangleViewOfSquare.setWidth(4.0);
        System.out.printf(Locale.ROOT, "После setWidth(4): ширина = %.1f, длина = %.1f%n",
                square.getWidth(), square.getLength());

        // Shape нельзя создать. Через Shape недоступны getRadius, getLength, getSide.
        // Через Rectangle недоступен getSide, даже когда фактический объект — Square.
    }
}
