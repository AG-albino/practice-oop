package pr01.enums;

class Pants extends Clothes implements MenClothing, WomenClothing {
    Pants(ClothingSize size, int price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        printDetails("Штаны");
    }

    @Override
    public void dressWomen() {
        printDetails("Штаны");
    }
}
