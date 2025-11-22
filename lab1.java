import java.util.Random;

/**
 * Лабораторна робота №1.
 * Номер залікової книжки: 3108
 */
public class lab1 {

    public static void main(String[] args) {
        try {
            // Розміри матриці (можна змінити за потребою)
            final int ROWS = 3;
            final int COLS = 3;
            
            // Ініціалізація матриць типу double
            double[][] matrixA = new double[ROWS][COLS];
            double[][] matrixB = new double[ROWS][COLS];
            double[][] matrixC = new double[ROWS][COLS];

            // Заповнення матриць випадковими числами
            fillMatrix(matrixA);
            fillMatrix(matrixB);

            System.out.println("Matrix A:");
            printMatrix(matrixA);
            System.out.println("Matrix B:");
            printMatrix(matrixB);

            // Завдання: C = A XOR B
            // Примітка: По-бітове XOR (^) не працює напряму з double.
            // Виконуємо приведення до long для виконання операції.
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    long aVal = (long) matrixA[i][j];
                    long bVal = (long) matrixB[i][j];
                    matrixC[i][j] = (double) (aVal ^ bVal);
                }
            }

            System.out.println("Matrix C (Result of XOR):");
            printMatrix(matrixC);

            // Завдання: Сума max елементів у парних стовпцях та min у непарних
            double totalSum = 0;

            for (int j = 0; j < COLS; j++) {
                double colExtreme = matrixC[0][j];

                // Парний номер стовпця (0, 2...): Шукаємо MAX
                if (j % 2 == 0) {
                    for (int i = 1; i < ROWS; i++) {
                        if (matrixC[i][j] > colExtreme) {
                            colExtreme = matrixC[i][j];
                        }
                    }
                    System.out.printf("Col %d (Even) Max: %.2f%n", j, colExtreme);
                } 
                // Непарний номер стовпця (1, 3...): Шукаємо MIN
                else {
                    for (int i = 1; i < ROWS; i++) {
                        if (matrixC[i][j] < colExtreme) {
                            colExtreme = matrixC[i][j];
                        }
                    }
                    System.out.printf("Col %d (Odd) Min: %.2f%n", j, colExtreme);
                }
                totalSum += colExtreme;
            }

            System.out.println("Total Sum: " + totalSum);

        } catch (Exception e) {
            // Обробка виключних ситуацій
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Метод для заповнення матриці випадковими значеннями
    private static void fillMatrix(double[][] matrix) {
        Random rand = new Random();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                // Генеруємо числа від 1 до 20 для зручності
                matrix[i][j] = 1 + rand.nextInt(20); 
            }
        }
    }

    // Метод для виведення матриці в консоль
    private static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double elem : row) {
                System.out.printf("%8.2f", elem);
            }
            System.out.println();
        }
        System.out.println();
    }
}