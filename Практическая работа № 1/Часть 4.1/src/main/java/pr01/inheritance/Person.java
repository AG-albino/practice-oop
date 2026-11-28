package pr01.inheritance;

// Перегруженный конструктор без параметров использует значения по умолчанию.
public class Person {
    private final String fullName;
    private final int age;

    public Person() { this("Имя не указано", 0); }

    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public void move() { System.out.println(fullName + " идёт."); }
    public void talk() { System.out.println(fullName + " говорит."); }

    @Override
    public String toString() { return fullName + ", возраст: " + age; }

    public static void main(String[] args) {
        Person[] people = { new Person(), new Person("Иван Николаев", 20) };
        for (Person person : people) {
            System.out.println(person);
            person.move();
            person.talk();
        }
    }
}
