package pr01.enums;

// Ателье отбирает вещи по тому, какой интерфейс реализует их класс.
public class Atelier {
    public void dressMan(Clothes[] selection) {
        for (Clothes clothes : selection) {
            if (clothes instanceof MenClothing) {
                ((MenClothing) clothes).dressMan();
            }
        }
    }

    public void dressWomen(Clothes[] selection) {
        for (Clothes clothes : selection) {
            if (clothes instanceof WomenClothing) {
                ((WomenClothing) clothes).dressWomen();
            }
        }
    }

    public static void main(String[] args) {
        Clothes[] selection = {
                new TShirt(ClothingSize.XXS, 900, "белый"),
                new Pants(ClothingSize.S, 2200, "синий"),
                new Skirt(ClothingSize.M, 1900, "зелёный"),
                new Tie(ClothingSize.L, 700, "чёрный")
        };
        Atelier atelier = new Atelier();
        System.out.println("Мужская одежда:");
        atelier.dressMan(selection);
        System.out.println("Женская одежда:");
        atelier.dressWomen(selection);
    }
}

interface MenClothing {
    void dressMan();
}

interface WomenClothing {
    void dressWomen();
}

// Размер, цвет и цена вынесены в общий класс для всех предметов одежды.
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

class TShirt extends Clothes implements MenClothing, WomenClothing {
    TShirt(ClothingSize size, int price, String color) { super(size, price, color); }
    @Override
    public void dressMan() { printDetails("Футболка"); }
    @Override
    public void dressWomen() { printDetails("Футболка"); }
}

class Pants extends Clothes implements MenClothing, WomenClothing {
    Pants(ClothingSize size, int price, String color) { super(size, price, color); }
    @Override
    public void dressMan() { printDetails("Штаны"); }
    @Override
    public void dressWomen() { printDetails("Штаны"); }
}

class Skirt extends Clothes implements WomenClothing {
    Skirt(ClothingSize size, int price, String color) { super(size, price, color); }
    @Override
    public void dressWomen() { printDetails("Юбка"); }
}

class Tie extends Clothes implements MenClothing {
    Tie(ClothingSize size, int price, String color) { super(size, price, color); }
    @Override
    public void dressMan() { printDetails("Галстук"); }
}
