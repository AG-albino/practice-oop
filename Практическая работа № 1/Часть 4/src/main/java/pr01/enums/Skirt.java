package pr01.enums;

class Skirt extends Clothes implements WomenClothing {
    Skirt(ClothingSize size, int price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressWomen() {
        printDetails("Юбка");
    }
}
