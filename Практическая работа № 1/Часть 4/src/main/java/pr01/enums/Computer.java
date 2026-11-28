package pr01.enums;

// Компьютер объединяет отдельные объекты процессора, памяти и монитора.
public class Computer {
    public enum Brand { LENOVO, ASUS, ACER, DELL }

    private final Brand brand;
    private final Processor processor;
    private final Memory memory;
    private final Monitor monitor;

    public Computer(Brand brand, Processor processor, Memory memory, Monitor monitor) {
        this.brand = brand;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
    }

    @Override
    public String toString() {
        return brand + ": " + processor.description() + ", " + memory.description()
                + ", " + monitor.description();
    }

    public static void main(String[] args) {
        Computer computer = new Computer(Brand.LENOVO, new Processor("Ryzen 5", 6),
                new Memory(16, "DDR4"), new Monitor(24, 1920, 1080));
        System.out.println(computer);
    }
}
