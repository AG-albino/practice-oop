package pr01.inheritance;

import java.util.Arrays;

// Матрица хранит прямоугольный массив строк и столбцов.
public class Matrix {
    private final double[][] entries;
    private final int rows;
    private final int columns;

    public Matrix(double[][] entries) {
        if (entries.length == 0 || entries[0].length == 0) {
            throw new IllegalArgumentException("Для матрицы требуются строки и столбцы.");
        }
        this.rows = entries.length;
        this.columns = entries[0].length;
        this.entries = new double[rows][];
        for (int row = 0; row < rows; row++) {
            if (entries[row].length != this.columns) {
                throw new IllegalArgumentException("Длина всех строк должна совпадать.");
            }
            this.entries[row] = entries[row].clone();
        }
    }

    public Matrix add(Matrix other) {
        if (rows != other.rows || columns != other.columns) {
            throw new IllegalArgumentException("Размеры складываемых матриц должны совпадать.");
        }
        double[][] result = new double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                result[row][column] = entries[row][column] + other.entries[row][column];
            }
        }
        return new Matrix(result);
    }

    public Matrix multiply(double factor) {
        double[][] result = new double[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                result[row][column] = entries[row][column] * factor;
            }
        }
        return new Matrix(result);
    }

    // Для каждого элемента результата перемножаем соответствующие элементы строки и столбца и складываем их.
    public Matrix multiply(Matrix other) {
        if (columns != other.rows) {
            throw new IllegalArgumentException("Для произведения число столбцов слева должно равняться числу строк справа.");
        }
        double[][] result = new double[rows][other.columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < other.columns; column++) {
                for (int i = 0; i < columns; i++) {
                    result[row][column] += entries[row][i] * other.entries[i][column];
                }
            }
        }
        return new Matrix(result);
    }

    public void print() {
        for (double[] row : entries) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void main(String[] args) {
        Matrix left = new Matrix(new double[][] { {1, 2}, {3, 4} });
        Matrix right = new Matrix(new double[][] { {2, 0}, {1, 2} });
        System.out.println("A + B:");
        left.add(right).print();
        System.out.println("2A:");
        left.multiply(2).print();
        System.out.println("A × B:");
        left.multiply(right).print();
    }
}
