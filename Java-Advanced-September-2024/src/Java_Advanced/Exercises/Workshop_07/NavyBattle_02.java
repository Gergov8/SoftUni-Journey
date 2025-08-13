package NORMAL_ADVANCED.EXERCISES.Workshop_07;

import java.util.Scanner;

public class NavyBattle_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        char[][] matrix = new char[n][n];

        fillMatrixXx(matrix, scanner);

        int[] coordinatesOfSubmarine = findSubmarine(matrix);
        int subRow = coordinatesOfSubmarine[0];
        int subCol = coordinatesOfSubmarine[1];

        int battleCruisersCount = 3;
        int submarineHealth = 3;

        String commands = scanner.nextLine();
        while (battleCruisersCount != 0 || submarineHealth != 0) {

            // up = row - 1
            // down = row + 1
            // left = col - 1
            // right = col + 1

            int newRow = subRow;
            int newCol = subCol;
            boolean shouldBreak = false;

            switch (commands) {
                case "up" :
                    if (matrix[subRow - 1][subCol] == '-') {
                        matrix[subRow][subCol] = '-';
                        matrix[subRow - 1][subCol] = 'S';
                        subRow--;
                    } else if (matrix[subRow - 1][subCol] == '*') {
                        submarineHealth--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow - 1][subCol] = 'S';
                        subRow--;
                        if (submarineHealth == 0) {
                            System.out.printf("Mission failed, U-9 disappeared! Last known coordinates [%d, %d]!%n", subRow, subCol);
                            shouldBreak = true;
                            break;
                        }
                    } else if (matrix[subRow - 1][subCol] == 'C') {
                        battleCruisersCount--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow - 1][subCol] = 'S';
                        subRow--;
                        if (battleCruisersCount == 0){
                            System.out.println("Mission accomplished, U-9 has destroyed all battle cruisers of the enemy!");
                            shouldBreak = true;
                            break;
                        }
                    }
                    break;
                case "down" :
                    if (matrix[subRow + 1][subCol] == '-') {
                        matrix[subRow][subCol] = '-';
                        matrix[subRow + 1][subCol] = 'S';
                        subRow++;
                    } else if (matrix[subRow + 1][subCol] == '*') {
                        submarineHealth--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow + 1][subCol] = 'S';
                        subRow++;
                        if (submarineHealth == 0) {
                            System.out.printf("Mission failed, U-9 disappeared! Last known coordinates [%d, %d]!%n", subRow, subCol);
                            shouldBreak = true;
                            break;
                        }
                    } else if (matrix[subRow + 1][subCol] == 'C') {
                        battleCruisersCount--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow + 1][subCol] = 'S';
                        subRow++;
                        if (battleCruisersCount == 0){
                            System.out.println("Mission accomplished, U-9 has destroyed all battle cruisers of the enemy!");
                            shouldBreak = true;
                            break;
                        }
                    }
                    break;
                case "left" :
                    if (matrix[subRow][subCol - 1] == '-') {
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol - 1] = 'S';
                        subCol--;
                    } else if (matrix[subRow][subCol - 1] == '*') {
                        submarineHealth--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol - 1] = 'S';
                        subCol--;
                        if (submarineHealth == 0) {
                            System.out.printf("Mission failed, U-9 disappeared! Last known coordinates [%d, %d]!%n", subRow, subCol);
                            shouldBreak = true;
                            break;
                        }
                    } else if (matrix[subRow][subCol - 1] == 'C') {
                        battleCruisersCount--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol - 1] = 'S';
                        subCol--;
                        if (battleCruisersCount == 0){
                            System.out.println("Mission accomplished, U-9 has destroyed all battle cruisers of the enemy!");
                            shouldBreak = true;
                            break;
                        }
                    }
                    break;
                case "right" :
                    if (matrix[subRow][subCol + 1] == '-') {
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol + 1] = 'S';
                        subCol++;
                    } else if (matrix[subRow][subCol + 1] == '*') {
                        submarineHealth--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol + 1] = 'S';
                        subCol++;
                        if (submarineHealth == 0) {
                            System.out.printf("Mission failed, U-9 disappeared! Last known coordinates [%d, %d]!%n", subRow, subCol);
                            shouldBreak = true;
                            break;
                        }
                    } else if (matrix[subRow][subCol + 1] == 'C') {
                        battleCruisersCount--;
                        matrix[subRow][subCol] = '-';
                        matrix[subRow][subCol + 1] = 'S';
                        subCol++;
                        if (battleCruisersCount == 0){
                            System.out.println("Mission accomplished, U-9 has destroyed all battle cruisers of the enemy!");
                            shouldBreak = true;
                            break;
                        }
                    }
                    break;
            }
            if (shouldBreak == true) {
                break;
            }

            commands = scanner.nextLine();
        }
        printMatrix(matrix);
    }

    private static void printMatrix(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col]);
            }
            System.out.println();
        }
    }

    private static int[] findSubmarine(char[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'S') {
                    return new int[]{row, col};
                }
            }
        }


        return null;
    }

    private static void fillMatrixXx(char[][] matrix, Scanner scanner) {

        for (int row = 0; row < matrix.length; row++) {
            char[] currentRow = scanner.nextLine().toCharArray();
            matrix[row] = currentRow;
        }
    }
}
