package NORMAL_ADVANCED.LESSONS.MultidimensionalArrays_02;

import java.util.Scanner;

public class PositionsOf_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int r = scanner.nextInt();
        int c = scanner.nextInt();

        int[][] matrix = new int[r][c];

        fillMatrix(matrix, scanner);

        int number = scanner.nextInt();
        boolean isNumberFound = false;

        for (int i = 0; i <= matrix.length - 1; i++) {
            for (int j = 0; j <= matrix[i].length - 1; j++) {
                if (matrix[i][j] == number){
                    System.out.println(i + " " + j);
                    isNumberFound = true;
                }
            }
        }
        if (!isNumberFound) {
            System.out.println("not found");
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
