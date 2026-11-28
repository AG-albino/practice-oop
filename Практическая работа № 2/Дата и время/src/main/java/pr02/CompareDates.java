package pr02;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CompareDates {
    public static void main(String[] args) throws ParseException {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите дату (дд.мм.гггг ЧЧ:мм):");
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        format.setLenient(false);
        Date entered = format.parse(input.nextLine());
        Date now = new Date();
        // Date хранит точный момент, поэтому сравниваем объекты, а строки выводим.
        if (entered.before(now)) {
            System.out.println("Введённая дата раньше системной.");
        } else if (entered.after(now)) {
            System.out.println("Введённая дата позже системной.");
        } else {
            System.out.println("Даты совпадают.");
        }
    }
}
