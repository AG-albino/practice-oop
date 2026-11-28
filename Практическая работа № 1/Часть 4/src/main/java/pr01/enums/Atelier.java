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
