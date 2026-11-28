package pr01.enums;

class Tie extends Clothes implements MenClothing {
    Tie(ClothingSize size, int price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        printDetails("Галстук");
    }
}
