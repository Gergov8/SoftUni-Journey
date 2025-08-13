package NORMAL_ADVANCED.LESSONS.MultidimensionalArrays_02;

import java.util.Scanner;

public class PrintDiagonalsOfSquareMatrix_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int[][] matrix = new int[n][n];

        fillMatrix(matrix, scanner);

        // 1. Намирам първостепенен диагонал
        printPrimaryDiagonal(matrix);
        // 2. Намирам второстепенен диагонал
        printSecondaryDiagonal(matrix);
    }

    private static void printSecondaryDiagonal(int[][] matrix) {

        System.out.println();
        int cols = 0;
        for (int row = matrix.length - 1; row >= 0; row--) {
            System.out.print(matrix[row][cols] + " ");
            cols++;
        }


    }

    private static void printPrimaryDiagonal(int[][] matrix) {

        // Главен диагонал: индекса на реда е равен на този на колоната
        for (int row = 0; row < matrix.length; row++) {

            System.out.print(matrix[row][row] + " ");

        }
    }

    private static void fillMatrix(int[][] matrix, Scanner scanner) {

        for (int rows = 0; rows <= matrix.length - 1; rows++) {

            for (int cols = 0; cols <= matrix[rows].length - 1; cols++) {
                matrix[rows][cols] = scanner.nextInt();
            }
        }
    }
}
