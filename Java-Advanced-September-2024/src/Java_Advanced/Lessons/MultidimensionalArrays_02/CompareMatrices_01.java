package NORMAL_ADVANCED.LESSONS.MultidimensionalArrays_02;

import java.util.Scanner;

public class CompareMatrices_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int rA = scanner.nextInt();
        int cA = scanner.nextInt();

        int[][] matrixA = new int[rA][cA];

        fillMatrix(matrixA, scanner);

        int rB = scanner.nextInt();
        int cB = scanner.nextInt();

        int[][] matrixB = new int[rB][cB];

        fillMatrix(matrixB, scanner);

        boolean areEqual = areEqual(matrixA, matrixB);
        if (areEqual) {
            System.out.println("equal");
        } else {
            System.out.println("not equal");
        }
    }

    private static boolean areEqual(int[][] matrixA, int[][] matrixB) {

        if (matrixA.length != matrixB.length || matrixA[0].length != matrixB[0].length) {
            return false;
        } else {
            for (int row = 0; row < matrixA.length; row++) {
                for (int col = 0; col < matrixA[row].length; col++) {
                    if (matrixA[row][col] != matrixB[row][col]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static void fillMatrix(int[][] matrix, Scanner scanner){

        for (int rows = 0; rows <= matrix.length - 1; rows++) {

            for (int cols = 0; cols <= matrix[rows].length - 1; cols++) {
                matrix[rows][cols] = scanner.nextInt();
            }
        }
    }
}
