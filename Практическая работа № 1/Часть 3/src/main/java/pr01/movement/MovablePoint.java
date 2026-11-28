package pr01.movement;

// При перемещении точки её координата меняется на скорость по соответствующей оси.
public class MovablePoint implements Movable {
    private int x;
    private int y;
    private final int xSpeed;
    private final int ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        if (xSpeed < 0 || ySpeed < 0) {
            throw new IllegalArgumentException("Скорость по каждой оси должна быть неотрицательной.");
        }
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    MovablePoint(MovablePoint point) {
        this(point.x, point.y, point.xSpeed, point.ySpeed);
    }

    public boolean sameSpeed(MovablePoint other) {
        return xSpeed == other.xSpeed && ySpeed == other.ySpeed;
    }

    @Override
    public void moveUp() { y -= ySpeed; }
    @Override
    public void moveDown() { y += ySpeed; }
    @Override
    public void moveLeft() { x -= xSpeed; }
    @Override
    public void moveRight() { x += xSpeed; }

    @Override
    public String toString() { return "(" + x + ", " + y + ")"; }
}
