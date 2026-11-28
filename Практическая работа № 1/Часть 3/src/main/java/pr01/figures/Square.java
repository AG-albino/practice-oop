package pr01.figures;

// Квадрат использует формулы прямоугольника и поддерживает равенство ширины и длины.
public class Square extends Rectangle {
    public Square() { this(1); }
    public Square(double side) { this(side, "blue", false); }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() { return getWidth(); }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setWidth(double side) { setSide(side); }
    @Override
    public void setLength(double side) { setSide(side); }
    @Override
    public String getType() { return "Square"; }

    @Override
    public String toString() {
        return getType() + "[side=" + getSide() + ", color=" + color + ", filled=" + filled + "]";
    }
}
