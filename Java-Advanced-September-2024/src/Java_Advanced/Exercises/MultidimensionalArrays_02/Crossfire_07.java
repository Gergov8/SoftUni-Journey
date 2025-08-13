package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Arrays;
import java.util.Scanner;

public class Crossfire_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] rowsAndCols = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int r = rowsAndCols[0];
        int c = rowsAndCols[1];

        int[][] matrix = new int[r][c];

        fillMatrix01(matrix, scanner);

        crossfire(matrix, scanner);
    }

    private static void crossfire(int[][] matrix, Scanner scanner) {
        String inputCommands = scanner.nextLine();

        while (!inputCommands.equals("Nuke it from orbit")) {

            String[] inputParts = inputCommands.split(" ");
            int row = Integer.parseInt(inputParts[0]);
            int col = Integer.parseInt(inputParts[1]);
            int radius = Integer.parseInt(inputParts[2]);

            for (int rows = row - radius; rows < matrix.length; rows++) {

                    matrix[rows][col] = 0;

            }
            for (int cols = col - radius; cols < matrix.length; cols++) {
                matrix[row][cols] = 0;
            }

            inputCommands = scanner.nextLine();
        }
    }

    private static void fillMatrix01(int[][] matrix, Scanner scanner) {
        int count = 1;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                matrix[row][col] = count++;
            }
        }
    }
}
