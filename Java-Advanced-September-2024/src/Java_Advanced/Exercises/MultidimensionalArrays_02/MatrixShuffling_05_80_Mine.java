package NORMAL_ADVANCED.EXERCISES.MultidimensionalArrays_02;

import java.util.Arrays;
import java.util.Scanner;

public class MatrixShuffling_05_80_Mine {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] rowsAndCols = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int r = rowsAndCols[0];
        int c = rowsAndCols[1];

        String[][] matrix = new String[r][c];

        fillMatrixX(matrix, scanner);

        commandsTaker(matrix, r, c, scanner);

        System.out.println();
    }

    private static void commandsTaker(String[][] matrix, int r, int c, Scanner scanner) {

        String commands = scanner.nextLine();

        while (!commands.equals("END")) {

            String[] commandParts = commands.split(" ");
            String commandType = commandParts[0];

            switch (commandType) {
                case "swap" :

                    int row1 = Integer.parseInt(commandParts[1]);
                    int col1 = Integer.parseInt(commandParts[2]);
                    int row2 = Integer.parseInt(commandParts[3]);
                    int col2 = Integer.parseInt(commandParts[4]);

                    if (row1 > r - 1 || col1 > c - 1 || row2 > r - 1 || col2 > c - 1) {
                        System.out.println("Invalid input!");
                    } else {
                        String secondSwapInput = matrix[row1][col1];
                        matrix[row1][col1] = matrix[row2][col2];
                        matrix[row2][col2] = secondSwapInput;
                        for (int row = 0; row < matrix.length; row++) {
                            for (int col = 0; col < matrix[row].length; col++) {

                                System.out.print(matrix[row][col] + " ");
                            }
                            System.out.println();
                        }
                    }

                    break;
                default :
                    System.out.println("Invalid input!");
                    break;
            }
            commands = scanner.nextLine();
        }
    }

    private static void fillMatrixX(String[][] matrix, Scanner scanner) {

        for (int row = 0; row < matrix.length; row++) {
                String input = scanner.nextLine();
                String[] inputParts = input.split(" ");
                matrix[row] = inputParts;
        }
    }
}
