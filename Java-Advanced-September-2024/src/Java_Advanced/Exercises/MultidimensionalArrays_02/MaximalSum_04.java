package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Scanner;

public class MaximalSum_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int r = scanner.nextInt();
        int c = scanner.nextInt();

        int[][] matrix = new int[r][c];

        fillMatriX(matrix, scanner);

        int biggestSubMatrixSum = 0;
        int startRow = 0;
        int startCol = 0;

        for (int row = 0; row < r - 2; row++) {
            for (int col = 0; col < c - 2; col++) {

                int sumOfSubMatrix = matrix[row][col] + matrix[row][col + 1] + matrix[row][col + 2]
                        + matrix[row + 1][col] + matrix[row + 1][col + 1] + matrix[row + 1][col + 2]
                        + matrix[row + 2][col] + matrix[row + 2][col + 1] + matrix[row + 2][col + 2];

                if (sumOfSubMatrix > biggestSubMatrixSum) {
                    biggestSubMatrixSum = sumOfSubMatrix;
                    startRow = row;
                    startCol = col;
                }
            }
        }
        System.out.println("Sum = " + biggestSubMatrixSum);
        System.out.println(matrix[startRow][startCol] + " " + matrix[startRow][startCol + 1] + " " + matrix[startRow][startCol + 2]);
        System.out.println(matrix[startRow + 1][startCol] + " " + matrix[startRow + 1][startCol + 1] + " " + matrix[startRow + 1][startCol + 2]);
        System.out.println(matrix[startRow + 2][startCol] + " " + matrix[startRow + 2][startCol + 1] + " " + matrix[startRow + 2][startCol + 2]);
    }

    private static void fillMatriX(int[][] matrix, Scanner scanner) {
        for (int rows = 0; rows <= matrix.length - 1; rows++) {

            for (int cols = 0; cols <= matrix[rows].length - 1; cols++) {
                matrix[rows][cols] = scanner.nextInt();
            }
        }
    }
}
