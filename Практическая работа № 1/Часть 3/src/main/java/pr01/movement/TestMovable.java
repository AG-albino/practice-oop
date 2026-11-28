package pr01.movement;

// Один способ вызова moveRight подходит для точки, круга и прямоугольника.
public class TestMovable {
    public static void main(String[] args) {
        MovablePoint point = new MovablePoint(2, 3, 2, 1);
        Movable[] objects = {
                point,
                new MovableCircle(5, point),
                new MovableRectangle(new MovablePoint(0, 0, 2, 1), new MovablePoint(5, 4, 2, 1))
        };
        for (Movable object : objects) {
            System.out.print(object + " -> ");
            object.moveUp();
            object.moveRight();
            System.out.println(object);
            object.moveDown();
            object.moveLeft();
        }
        try {
            new MovableRectangle(point, new MovablePoint(5, 4, 3, 1));
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
