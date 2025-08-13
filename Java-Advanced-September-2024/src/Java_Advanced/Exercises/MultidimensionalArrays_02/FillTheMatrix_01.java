package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Scanner;

public class FillTheMatrix_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        String[] inputParts = input.split(", ");
        int n = Integer.parseInt(inputParts[0]);
        String typeOfFilling = inputParts[1];

        int[][] matrix = new int[n][n];

        if (typeOfFilling.equals("A")) {
            fillMatrixAAndPrint(matrix, scanner);
        } else if (typeOfFilling.equals("B")) {
            fillMatrixBAndPrint(matrix, scanner);
        }
    }

    private static void fillMatrixBAndPrint(int[][] matrix, Scanner scanner) {
        int count = 0;
        for (int col = 0; col < matrix.length; col++) {

            if (col % 2 == 0) {
                for (int row = 0; row < matrix[col].length; row++) {
                    count++;
                    matrix[row][col] = count;
                }
            } else {
                for (int row = matrix[col].length - 1; row >= 0; row--) {
                    count++;
                    matrix[row][col] = count;
                }
            }
        }
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }

    private static void fillMatrixAAndPrint(int[][] matrix, Scanner scanner) {
        int count = 0;
        for (int col = 0; col < matrix.length; col++) {

            for (int row = 0; row < matrix[col].length; row++) {
                count++;
                matrix[row][col] = count;
            }
        }

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }
}
