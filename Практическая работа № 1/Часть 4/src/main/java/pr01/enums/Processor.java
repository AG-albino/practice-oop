package pr01.enums;

// Запись хранит модель процессора и число его ядер.
public record Processor(String model, int cores) {
    public String description() {
        return model + " (" + cores + " ядер)";
    }
}
