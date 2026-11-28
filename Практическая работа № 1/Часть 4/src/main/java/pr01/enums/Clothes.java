package pr01.enums;

// Размер, цвет и цена хранятся в общем классе для всех предметов одежды.
abstract class Clothes {
    private final ClothingSize size;
    private final int price;
    private final String color;

    Clothes(ClothingSize size, int price, String color) {
        this.size = size;
        this.price = price;
        this.color = color;
    }

    protected void printDetails(String name) {
        System.out.printf("%s, %s (EU %d, %s), %s, %d руб.%n",
                name, size, size.getEuroSize(), size.getDescription(), color, price);
    }
}
