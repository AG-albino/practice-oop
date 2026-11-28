package pr02;

import java.text.DateFormat;
import java.util.Calendar;

public class StudentBirthDate {
    public static void main(String[] args) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(2005, Calendar.APRIL, 12);
        Student student = new Student("Иван Петров", calendar.getTime());
        // Один объект Student выводится в трёх форматах.
        System.out.println(student.toString(DateFormat.SHORT));
        System.out.println(student.toString(DateFormat.MEDIUM));
        System.out.println(student.toString(DateFormat.FULL));
    }
}
