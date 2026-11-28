package pr01.enums;

class TShirt extends Clothes implements MenClothing, WomenClothing {
    TShirt(ClothingSize size, int price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        printDetails("Футболка");
    }

    @Override
    public void dressWomen() {
        printDetails("Футболка");
    }
}
