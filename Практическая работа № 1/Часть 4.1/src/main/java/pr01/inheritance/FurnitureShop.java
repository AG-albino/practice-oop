package pr01.inheritance;

import java.util.LinkedHashMap;
import java.util.Map;

// Магазин оперирует общей коллекцией Furniture и считает стоимость заказа для разных видов мебели.
public class FurnitureShop {
    private final Map<String, Furniture> stock = new LinkedHashMap<>();

    public void add(Furniture item) {
        stock.put(item.getCode(), item);
    }

    public void printCatalogue() {
        for (Furniture item : stock.values()) {
            System.out.println(item);
        }
    }

    public boolean sell(String code) {
        Furniture item = stock.remove(code);
        if (item == null) {
            return false;
        }
        System.out.println("Продано: " + item);
        return true;
    }

    public static void main(String[] args) {
        FurnitureShop shop = new FurnitureShop();
        shop.add(new Chair("CH1", 3500, "берёза"));
        shop.add(new Table("TB1", 14200, 4));
        System.out.println("Каталог:");
        shop.printCatalogue();
        shop.sell("CH1");
        System.out.println("Остаток:");
        shop.printCatalogue();
    }
}

abstract class Furniture {
    private final String code;
    private final int price;

    Furniture(String code, int price) {
        this.code = code;
        this.price = price;
    }

    public String getCode() { return code; }

    protected abstract String describe();

    @Override
    public String toString() { return code + ": " + describe() + ", " + price + " руб."; }
}

class Chair extends Furniture {
    private final String wood;

    Chair(String code, int price, String wood) {
        super(code, price);
        this.wood = wood;
    }

    @Override
    protected String describe() { return "стул, материал: " + wood; }
}

class Table extends Furniture {
    private final int seats;

    Table(String code, int price, int seats) {
        super(code, price);
        this.seats = seats;
    }

    @Override
    protected String describe() { return "стол, мест: " + seats; }
}
