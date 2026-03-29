import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class Main {
    private static final int ROWS = 2;
    private static final int COLUMNS = 3;

    public static void main(String[] args) {
        int[][] matrix = generateMatrix(ROWS, COLUMNS);

        System.out.println("Developer: Domashenko K. S.");
        System.out.println("Laboratory work No. 1");
        System.out.println("Variant 9");
        System.out.println();

        System.out.println("Matrix A before processing:");
        printMatrix(matrix);
        System.out.println();

        System.out.println("Numbers that occur more than once:");
        printRepeatedNumbers(matrix);
        System.out.println();

        System.out.println("Matrix A after processing:");
        printMatrix(matrix);
    }

    private static int[][] generateMatrix(int rows, int columns) {
        Random random = new Random();
        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = random.nextInt(10); // numbers from 0 to 9
            }
        }

        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private static void printRepeatedNumbers(int[][] matrix) {
        Map<Integer, Integer> counts = new LinkedHashMap<>();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                int value = matrix[i][j];
                counts.put(value, counts.getOrDefault(value, 0) + 1);
            }
        }

        boolean found = false;

        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey());
                found = true;
            }
        }

        if (!found) {
            System.out.println("There are no repeated numbers.");
        }
    }
}