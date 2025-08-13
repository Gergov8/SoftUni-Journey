package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Map;
import java.util.Scanner;

public class DiagonalDifference_03 {
    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);

        int n = scanner.nextInt();

        int[][] matrix = new int[n][n];

        fillMatrix1(matrix, scanner);
        matrix1BothDiagonalsSum(matrix, scanner);
    }

    private static void matrix1BothDiagonalsSum(int[][] matrix, Scanner scanner) {

        int col = 0;
        int num = 0;
        for (int row = 0; row < matrix.length; row++) {
            num += matrix[row][col];
            col++;
        }

        int col2 = 0;
        int num2 = 0;
        for (int row = matrix.length - 1; row >= 0; row--) {
            num2 += matrix[row][col2];
            col2++;
        }
        System.out.println(Math.abs(num - num2));
    }

    private static void fillMatrix1(int[][] matrix, Scanner scanner) {
        for (int rows = 0; rows <= matrix.length - 1; rows++) {

            for (int cols = 0; cols <= matrix[rows].length - 1; cols++) {
                matrix[rows][cols] = scanner.nextInt();
            }
        }
    }
}
