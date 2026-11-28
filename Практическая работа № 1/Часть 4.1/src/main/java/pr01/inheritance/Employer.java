package pr01.inheritance;

// Базовый годовой доход получается умножением месячного дохода на 12.
public class Employer {
    private final String firstName;
    private final String lastName;
    private final double income;

    public Employer(String firstName, String lastName, double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.income = income;
    }

    public double getIncome() { return 12 * income; }

    public String getFullName() { return firstName + " " + lastName; }

    public static void main(String[] args) {
        Employer manager = new Manager("Анна", "Смирнова", 70000, 120000);
        Employer[] staff = { new Employer("Иван", "Петров", 60000), manager };
        for (Employer employer : staff) {
            System.out.printf(java.util.Locale.ROOT, "%s: годовой доход %.2f руб.%n",
                    employer.getFullName(), employer.getIncome());
        }
    }
}
