package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Scanner;

public class MatrixOfPalindromes_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int r = scanner.nextInt();
        int c = scanner.nextInt();

        String[][] matrix = new String[r][c];

        fillMatrixOfPalindromesAndPrint(matrix, scanner);
    }

    private static void fillMatrixOfPalindromesAndPrint(String[][] matrix, Scanner scanner) {
        char alphabet = 'a';
        char alphabet3 = 'a';

        for (int row = 0; row < matrix.length; row++) {

            char alphabet2 = 'a';

            for (int col = 0; col < matrix[row].length; col++) {

                String input = alphabet + "" + ((char) (alphabet2 + row)) + "" + alphabet3;
                matrix[row][col] = input;
                alphabet2++;
            }
            alphabet++;
            alphabet3++;
        }
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
    }
}
