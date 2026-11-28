package pr02;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AssignmentTime {
    public static void main(String[] args) throws ParseException {
        if (args.length == 0) {
            System.out.println("Укажите дату получения задания в кавычках.");
            return;
        }
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        format.setLenient(false);
        Date received = format.parse(args[0]);
        // Время сдачи показывает текущий момент запуска.
        Date submitted = new Date();
        System.out.println("Фамилия: Голопанов");
        System.out.println("Получено: " + format.format(received));
        System.out.println("Сдача: " + format.format(submitted));
    }
}
