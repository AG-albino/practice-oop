package pr01.enums;

// Для каждого каталога заданы название и доступные товары.
enum Catalogue {
    BOOKS("Книги", new Product("Алгоритмы", 960), new Product("Основы Java", 1250)),
    OFFICE("Канцтовары", new Product("Тетрадь", 150), new Product("Ручка", 90));

    final String title;
    final Product[] products;

    Catalogue(String title, Product... products) {
        this.title = title;
        this.products = products;
    }
}
