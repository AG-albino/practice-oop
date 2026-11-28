package pr02;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static final Locale RU = Locale.forLanguageTag("ru-RU");

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите номер задания от 1 до 4.");
            return;
        }
        try (Scanner input = new Scanner(System.in, "UTF-8")) {
            switch (args[0]) {
                case "1" -> {
                    Date received = parseDate(args[1]);
                    System.out.println("Фамилия: Голопанов");
                    printDate("Получено", received);
                    printDate("Сдача (момент запуска)", new Date());
                }
                case "2" -> {
                    System.out.println("Введите дату и время (дд.мм.гггг ЧЧ:мм):");
                    Date entered = parseDate(input.nextLine());
                    Date now = new Date();
                    printDate("Системное время", now);
                    int comparison = entered.compareTo(now);
                    System.out.println(comparison < 0 ? "Введённая дата раньше"
                            : comparison > 0 ? "Введённая дата позже" : "Даты совпадают");
                }
                case "3" -> {
                    Student student = new Student("Иван Петров", parseDate("12.04.2005 00:00"));
                    System.out.println(student.toString(DateFormat.SHORT));
                    System.out.println(student);
                    System.out.println(student.toString(DateFormat.FULL));
                }
                case "4" -> {
                    System.out.println("Введите год, месяц, день, часы и минуты:");
                    Calendar calendar = Calendar.getInstance();
                    calendar.clear();
                    calendar.setLenient(false);
                    // В Calendar январь имеет номер 0.
                    calendar.set(input.nextInt(), input.nextInt() - 1, input.nextInt(),
                            input.nextInt(), input.nextInt(), 0);
                    Date date = calendar.getTime();
                    printDate("Date", date);
                    System.out.println("Calendar (мс): " + calendar.getTimeInMillis());
                    System.out.println("Совпадение: " + (date.getTime() == calendar.getTimeInMillis()));
                }
                default -> System.out.println("Укажите номер задания от 1 до 4.");
            }
        }
    }

    private static Date parseDate(String text) {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm", RU);
        format.setLenient(false);
        ParsePosition position = new ParsePosition(0);
        Date date = format.parse(text, position);
        if (date == null || position.getIndex() != text.length()) {
            throw new IllegalArgumentException("Неверная дата: " + text);
        }
        return date;
    }

    private static void printDate(String label, Date date) {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss z", RU);
        System.out.println(label + ": " + format.format(date));
    }
}
