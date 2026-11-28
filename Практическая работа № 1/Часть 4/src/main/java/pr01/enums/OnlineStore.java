package pr01.enums;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OnlineStore {
    private enum Catalogue {
        BOOKS("Книги", new Product("Алгоритмы", 960), new Product("Основы Java", 1250)),
        OFFICE("Канцтовары", new Product("Тетрадь", 150), new Product("Ручка", 90));

        final String title;
        final Product[] products;

        Catalogue(String title, Product... products) {
            this.title = title;
            this.products = products;
        }
    }

    private record Product(String name, int price) {
        @Override
        public String toString() { return name + " — " + price + " руб."; }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in, "UTF-8");
        System.out.println("Введите логин и пароль:");
        if (!input.hasNext() || !input.next().equals("demo")
                || !input.hasNext() || !input.next().equals("study123")) {
            System.out.println("Неверный логин или пароль.");
            return;
        }
        System.out.println("Вход выполнен.");
        Catalogue[] catalogues = Catalogue.values();
        List<Product> cart = new ArrayList<>();
        while (true) {
            for (int i = 0; i < catalogues.length; i++) {
                System.out.println((i + 1) + " — " + catalogues[i].title);
            }
            System.out.println("0 — купить, -1 — выйти. Выберите каталог:");
            if (!input.hasNextInt()) return;
            int choice = input.nextInt();
            if (choice == -1) return;
            if (choice == 0) {
                buy(cart);
            } else if (choice >= 1 && choice <= catalogues.length) {
                Product[] products = catalogues[choice - 1].products;
                for (int i = 0; i < products.length; i++) {
                    System.out.println((i + 1) + " — " + products[i]);
                }
                System.out.println("Выберите товар (0 — назад):");
                if (!input.hasNextInt()) return;
                int item = input.nextInt();
                if (item >= 1 && item <= products.length) {
                    cart.add(products[item - 1]);
                    System.out.println("В корзине: " + products[item - 1].name());
                }
            }
        }
    }

    // При покупке печатаем товары и их общую стоимость.
    private static void buy(List<Product> cart) {
        if (cart.isEmpty()) {
            System.out.println("Корзина пуста.");
            return;
        }
        int total = 0;
        for (Product product : cart) {
            System.out.println(product);
            total += product.price();
        }
        System.out.println("Покупка оформлена. Итого: " + total + " руб.");
        cart.clear();
    }
}
