package pr02;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

// Класс хранит имя и дату рождения и умеет печатать её в нескольких форматах.
public class Student {
    private final String fullName;
    private final Date birthDate;

    public Student(String fullName, Date birthDate) {
        this.fullName = fullName;
        // Создаём копию Date, чтобы изменения исходного объекта не меняли дату рождения студента.
        this.birthDate = new Date(birthDate.getTime());
    }

    public String formatBirthDate(int style) {
        return DateFormat.getDateInstance(style, Locale.forLanguageTag("ru-RU")).format(birthDate);
    }

    @Override
    public String toString() {
        return toString(DateFormat.MEDIUM);
    }

    public String toString(int birthDateStyle) {
        return fullName + ", дата рождения: " + formatBirthDate(birthDateStyle);
    }
}
