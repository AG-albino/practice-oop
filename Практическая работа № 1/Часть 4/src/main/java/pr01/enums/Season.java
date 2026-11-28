package pr01.enums;

// Каждое время года — константа со своим названием и температурой. SUMMER задаёт особое описание.
public enum Season {
    WINTER("Зима", -6),
    SPRING("Весна", 7),
    SUMMER("Лето", 19) {
        @Override
        public String getDescription() {
            return "Тёплое время года";
        }
    },
    AUTUMN("Осень", 6);

    private final String displayName;
    private final int averageTemperature;

    Season(String displayName, int averageTemperature) {
        this.displayName = displayName;
        this.averageTemperature = averageTemperature;
    }

    public String getDisplayName() { return displayName; }
    public int getAverageTemperature() { return averageTemperature; }
    public String getDescription() { return "Холодное время года"; }

    public static void main(String[] args) {
        Season favorite = SUMMER;
        System.out.print("Любимое время года: ");
        printSeason(favorite);
        printPreference(favorite);
        for (Season season : Season.values()) {
            printSeason(season);
        }
    }

    private static void printSeason(Season season) {
        System.out.printf("%s, %d °C, %s%n", season.getDisplayName(),
                season.getAverageTemperature(), season.getDescription());
    }

    private static void printPreference(Season season) {
        switch (season) {
            case WINTER: System.out.println("Я люблю зиму"); break;
            case SPRING: System.out.println("Я люблю весну"); break;
            case SUMMER: System.out.println("Я люблю лето"); break;
            case AUTUMN: System.out.println("Я люблю осень"); break;
        }
    }
}
