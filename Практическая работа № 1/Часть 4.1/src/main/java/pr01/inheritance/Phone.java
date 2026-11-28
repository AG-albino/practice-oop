package pr01.inheritance;

// Перегрузки receiveCall принимают имя или имя с номером. Три точки в sendMessage обозначают переменное число номеров.
public class Phone {
    private final String number;
    private final String model;
    private double weight;

    public Phone() { this("не задан", "не задана"); }

    public Phone(String number, String model) {
        this.number = number;
        this.model = model;
    }

    public Phone(String number, String model, double weight) {
        this(number, model);
        this.weight = weight;
    }

    public String getNumber() { return number; }

    public void receiveCall(String caller) {
        System.out.println("Звонит " + caller);
    }

    public void receiveCall(String caller, String callerNumber) {
        receiveCall(caller + " (" + callerNumber + ")");
    }

    public void sendMessage(String... numbers) {
        for (String recipient : numbers) {
            System.out.println("Номер получателя: " + recipient);
        }
    }

    @Override
    public String toString() {
        return "Номер: " + number + ", модель: " + model + ", масса: " + weight + " г";
    }

    public static void main(String[] args) {
        Phone[] phones = {
                new Phone("+79001002030", "Model A", 174),
                new Phone("+79004005060", "Model B"),
                new Phone()
        };
        String[] callers = { "Анна", "Виктор", "Мария" };
        for (int i = 0; i < phones.length; i++) {
            System.out.println(phones[i]);
            phones[i].receiveCall(callers[i]);
            System.out.println("Мой номер: " + phones[i].getNumber());
        }
        phones[0].receiveCall("Анна", "+79001234567");
        phones[0].sendMessage(phones[0].getNumber(), phones[1].getNumber());
    }
}
