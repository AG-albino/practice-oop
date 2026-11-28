import java.util.Locale;

// Обычный метод вызывает статический метод.
final class C {
    void method1() {
        method2();
    }

    static void method2() {
        Circle circle = new Circle();
        System.out.printf(Locale.ROOT, "Площадь круга из примера C: %.2f%n", circle.getArea());
    }
}
