// Примеры сравнивают обработку внутри метода и передачу ошибки вызывающему коду.
final class ThrowsDemo {
    private ThrowsDemo() {
    }

    static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null Key in getDetails");
        }
        return "data for " + key;
    }

    static String getDetailsWithHandler(String key) {
        try {
            return getDetails(key);
        } catch (NullPointerException exception) {
            return "Внутри getDetails: " + exception.getMessage();
        }
    }

    static void printMessage(String key) {
        System.out.println(getDetails(key));
    }
}
