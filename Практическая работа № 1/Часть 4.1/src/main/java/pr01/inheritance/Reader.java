package pr01.inheritance;

import java.time.LocalDate;
import java.util.Arrays;

// Перегрузки takeBook и returnBook принимают количество, названия или объекты книг.
public class Reader {
    private final String fullName;
    private final String cardNumber;
    private final String faculty;
    private final LocalDate birthDate;
    private final String phone;

    public Reader(String fullName, String cardNumber, String faculty, LocalDate birthDate, String phone) {
        this.fullName = fullName;
        this.cardNumber = cardNumber;
        this.faculty = faculty;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    public void takeBook() { takeBook(1); }
    public void takeBook(int count) { printCount("взял", count); }
    public void takeBook(String... titles) { printTitles("взял", titles); }
    public void takeBook(Book... books) { takeBook(titles(books)); }

    public void returnBook() { returnBook(1); }
    public void returnBook(int count) { printCount("вернул", count); }
    public void returnBook(String... titles) { printTitles("вернул", titles); }
    public void returnBook(Book... books) { returnBook(titles(books)); }

    private static String[] titles(Book[] books) {
        return Arrays.stream(books).map(Book::title).toArray(String[]::new);
    }

    private void printCount(String action, int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество книг должно быть положительным.");
        }
        String noun = "книг";
        int tensAndUnits = count % 100;
        if (tensAndUnits < 11 || tensAndUnits > 14) {
            int units = count % 10;
            if (units == 1) {
                noun = "книгу";
            } else if (units >= 2 && units <= 4) {
                noun = "книги";
            }
        }
        System.out.printf("%s %s %d %s%n", fullName, action, count, noun);
    }

    private void printTitles(String action, String[] titles) {
        System.out.printf("%s %s книги: %s%n", fullName, action, String.join(", ", titles));
    }

    @Override
    public String toString() {
        return fullName + ", билет " + cardNumber + ", " + faculty + ", " + birthDate + ", " + phone;
    }

    public static void main(String[] args) {
        Reader[] readers = {
                new Reader("Петров В. В.", "128", "ИТ", LocalDate.of(2005, 3, 20), "+79001002030"),
                new Reader("Сидоров М. П.", "129", "ИТ", LocalDate.of(2004, 12, 15), "+79004005060")
        };
        for (Reader reader : readers) {
            System.out.println(reader);
        }
        Book[] books = { new Book("Приключения", "В. Орлов"),
                new Book("Словарь", "А. Соколов"), new Book("Энциклопедия", "С. Волков") };
        readers[0].takeBook(3);
        readers[0].takeBook("Приключения", "Словарь", "Энциклопедия");
        readers[0].takeBook(books);
        readers[0].returnBook(books);
        readers[0].returnBook("Приключения", "Словарь", "Энциклопедия");
        readers[0].returnBook(3);
    }
}
