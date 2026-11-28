package pr01.inheritance;

// Базовый класс хранит имя, а школьник и студент добавляют класс или курс.
public class Learner {
    private final String fullName;

    public Learner(String fullName) { this.fullName = fullName; }
    public String getFullName() { return fullName; }

    public static void main(String[] args) {
        Learner[] learners = { new SchoolPupil("Илья Соколов", 9),
                new Student("Ирина Козлова", 2), new SchoolPupil("Нина Васильева", 10) };

        System.out.println("Студенты:");
        for (Learner learner : learners) {
            if (learner instanceof Student) {
                System.out.println(learner);
            }
        }
        System.out.println("Школьники:");
        for (Learner learner : learners) {
            if (learner instanceof SchoolPupil) {
                System.out.println(learner);
            }
        }
    }
}

class SchoolPupil extends Learner {
    private final int grade;

    SchoolPupil(String fullName, int grade) {
        super(fullName);
        this.grade = grade;
    }

    @Override
    public String toString() { return getFullName() + ", класс " + grade; }
}

class Student extends Learner {
    private final int year;

    Student(String fullName, int year) {
        super(fullName);
        this.year = year;
    }

    @Override
    public String toString() { return getFullName() + ", курс " + year; }
}
