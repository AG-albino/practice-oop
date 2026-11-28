package pr01.enums;

// Запись хранит диагональ и разрешение монитора в пикселях.
public record Monitor(int diagonalInches, int widthPixels, int heightPixels) {
    public String description() {
        return diagonalInches + "″, " + widthPixels + " × " + heightPixels;
    }
}
