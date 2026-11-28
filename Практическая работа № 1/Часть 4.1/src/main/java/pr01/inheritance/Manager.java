package pr01.inheritance;

// При расчёте годового дохода менеджер прибавляет премию к результату базового метода.
public class Manager extends Employer {
    private final double averageSum;

    public Manager(String firstName, String lastName, double income, double averageSum) {
        super(firstName, lastName, income);
        this.averageSum = averageSum;
    }

    @Override
    public double getIncome() { return super.getIncome() + averageSum; }
}
