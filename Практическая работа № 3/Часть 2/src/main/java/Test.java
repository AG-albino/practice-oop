// Факториал вычисляется статическим методом без обращения к полям.
final class Test {
    private int count;

    public static void main(String[] args) {
        Test example = new Test();
        System.out.println(example.getCount());
        System.out.println(factorial(5));
    }

    public int getCount() {
        return count;
    }

    public static int factorial(int n) {
        int result = 1;
        for (int factor = 1; factor <= n; factor++) {
            result *= factor;
        }
        return result;
    }
}
