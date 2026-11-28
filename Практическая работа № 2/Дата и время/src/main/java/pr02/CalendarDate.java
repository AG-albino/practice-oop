package pr02;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class CalendarDate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите год, месяц, день, часы и минуты:");
        int year = input.nextInt();
        int month = input.nextInt();
        int day = input.nextInt();
        int hour = input.nextInt();
        int minute = input.nextInt();

        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setLenient(false);
        // Calendar считает месяцы от нуля.
        calendar.set(year, month - 1, day, hour, minute, 0);
        Date date = calendar.getTime();
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        System.out.println("Calendar: " + calendar.getTimeInMillis() + " мс");
        System.out.println("Date: " + format.format(date));
    }
}
