package pr01.movement;

// Для перемещения прямоугольника оба его угла должны двигаться с одинаковой скоростью.
public class MovableRectangle implements Movable {
    private final MovablePoint topLeft;
    private final MovablePoint bottomRight;

    public MovableRectangle(MovablePoint topLeft, MovablePoint bottomRight) {
        if (!topLeft.sameSpeed(bottomRight)) {
            throw new IllegalArgumentException("Скорости углов прямоугольника должны совпадать.");
        }
        this.topLeft = new MovablePoint(topLeft);
        this.bottomRight = new MovablePoint(bottomRight);
    }

    @Override
    public void moveUp() { topLeft.moveUp(); bottomRight.moveUp(); }
    @Override
    public void moveDown() { topLeft.moveDown(); bottomRight.moveDown(); }
    @Override
    public void moveLeft() { topLeft.moveLeft(); bottomRight.moveLeft(); }
    @Override
    public void moveRight() { topLeft.moveRight(); bottomRight.moveRight(); }

    @Override
    public String toString() {
        return "MovableRectangle[topLeft=" + topLeft + ", bottomRight=" + bottomRight + "]";
    }
}
