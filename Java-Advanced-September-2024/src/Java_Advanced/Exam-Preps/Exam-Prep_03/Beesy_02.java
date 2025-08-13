package NORMAL_ADVANCED.EXAM_PREPARATION_02;

import java.sql.Array;
import java.util.Collections;
import java.util.Scanner;

public class Beesy_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        char[][] matrix = new char[n][n];

        fillMatrix(matrix, scanner);

        int[] myBeeCoordinates = findMyBee(matrix);
        int row = myBeeCoordinates[0];
        int col = myBeeCoordinates[1];

        int energy = 15;
        int nectar = 0;
        String commands = scanner.nextLine();
        while (energy != 0) {

            // up = row - 1
            // down = row + 1
            // left = col - 1
            // right = col + 1

            int newRow = row;
            int newCol = col;

            boolean shouldBreak = false;
            switch (commands) {
                case "up":
                    if (row - 1 < 0) {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[n - 1][col])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[n - 1][col]));
                            matrix[n - 1][col] = 'B';
                        } else if (matrix[n - 1][col] == 'H') {
                            matrix[n - 1][col] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[n - 1][col] = 'B';
                        }
                        row = n - 1;
                    } else {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row - 1][col])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row - 1][col]));
                            matrix[row - 1][col] = 'B';
                        } else if (matrix[row - 1][col] == 'H') {
                            matrix[row - 1][col] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row - 1][col] = 'B';
                        }
                        row--;
                    }

                    energy--;
                    break;
                case "down":
                    if (row + 1 == n) {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[0][col])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[0][col]));
                            matrix[0][col] = 'B';
                        } else if (matrix[0][col] == 'H') {
                            matrix[0][col] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[0][col] = 'B';
                        }
                        row = 0;
                    } else {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row + 1][col])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row + 1][col]));
                            matrix[row + 1][col] = 'B';
                        } else if (matrix[row + 1][col] == 'H') {
                            matrix[row + 1][col] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row + 1][col] = 'B';
                        }
                        row++;
                    }

                    energy--;
                    break;
                case "left":
                    if (col - 1 < 0) {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row][n - 1])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row][n - 1]));
                            matrix[row][n - 1] = 'B';
                        } else if (matrix[row][n - 1] == 'H') {
                            matrix[row][n - 1] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row][n - 1] = 'B';
                        }
                        col = n - 1;
                    } else {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row][col - 1])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row][col - 1]));
                            matrix[row][col - 1] = 'B';
                        } else if (matrix[row][col - 1] == 'H') {
                            matrix[row][col - 1] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row][col - 1] = 'B';
                        }
                        col--;
                    }

                    energy--;
                    break;
                case "right":
                    if (col + 1 == n) {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row][0])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row][0]));
                            matrix[row][0] = 'B';
                        } else if (matrix[row][0] == 'H') {
                            matrix[row][0] = 'B';
                            shouldBreak = true;
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row][0] = 'B';
                        }
                        col = 0;
                    } else {
                        matrix[row][col] = '-';
                        if (Character.isDigit(matrix[row][col + 1])) {
                            nectar += Integer.parseInt(String.valueOf(matrix[row][col + 1]));
                            matrix[row][col + 1] = 'B';
                        } else if (matrix[row][col + 1] == 'H') {
                            shouldBreak = true;
                            matrix[row][col + 1] = 'B';
                            if (nectar >= 30) {
                                System.out.printf("Great job, Beesy! The hive is full. Energy left: %d%n", energy - 1);
                            } else if (nectar < 30) {
                                System.out.println("Beesy did not manage to collect enough nectar.");
                            }
                            break;
                        } else {
                            matrix[row][col + 1] = 'B';
                        }
                        col++;
                    }

                    energy--;
                    break;
            }

            if (energy == 0 && nectar > 30) {
                energy = nectar - 30;
                nectar = 30;
            }
            if (shouldBreak) {
                break;
            }
            commands = scanner.nextLine();
        }

        boolean isInHive = isInHive(matrix);

        if (isInHive == false) {
                System.out.println("This is the end! Beesy ran out of energy.");
        }

        printMatrix(matrix);
    }

    private static void fillMatrix(char[][] matrix, Scanner scanner) {
        for (int row = 0; row < matrix.length; row++) {
            char[] currentRow = scanner.nextLine().toCharArray();
            matrix[row] = currentRow;
        }
    }

    private static void printMatrix(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col]);
            }
            System.out.println();
        }
    }

    private static boolean isInHive(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'H') {
                    return false;
                }
            }
        }
        return true;
    }

    private static int[] findMyBee(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'B') {
                    return new int[]{row, col};
                }
            }
        }
        return null;
    }
}



