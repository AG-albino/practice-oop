package pr01.enums;

// Товар хранит название и цену в рублях.
record Product(String name, int price) {
    @Override
    public String toString() {
        return name + " — " + price + " руб.";
    }
}
