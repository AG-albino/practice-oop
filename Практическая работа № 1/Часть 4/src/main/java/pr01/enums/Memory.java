package pr01.enums;

// Запись хранит объём оперативной памяти в гигабайтах и её тип.
public record Memory(int capacityGb, String type) {
    public String description() {
        return capacityGb + " ГБ " + type;
    }
}
