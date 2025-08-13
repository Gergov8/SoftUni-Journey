package NORMAL_ADVANCED.EXAM_PREPARATION_01.Task_02_Matrix;

import java.util.Scanner;

public class EscapeTheMaze_02_MATRIX {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        char[][] matrix = new char[n][n];

        fillMatrix(matrix, scanner);

        int[] playerPos = findPlayer(matrix);

        int row = playerPos[0];
        int col = playerPos[1];

        String commands = scanner.nextLine();
        int health = 100;
        while (health != 0) {

            // up = row - 1
            // down = row + 1
            // left = col - 1
            // right = col + 1

            int newRow = row;
            int newCol = col;

            boolean shouldBreak = false;

            switch (commands) {
                case "up" :

                    if (row - 1 < 0) {

                    } else {
                        if (matrix[row - 1][col] == 'M') {
                            health -= 40;
                            if (health > 0) {
                                matrix[row - 1][col] = 'P';
                                matrix[row][col] = '-';
                                row--;
                            } else {
                                matrix[row - 1][col] = 'P';
                                matrix[row][col] = '-';
                                shouldBreak = true;
                                if (health < 0) {
                                    health = 0;
                                }
                                System.out.println("Player is dead. Maze over!");
                                System.out.println("Player's health: " + health + " units");
                                row--;
                                break;
                            }
                        } else if (matrix[row - 1][col] == 'H') {
                            health += 15;
                            if (health > 100) {
                                health = 100;
                            }
                            matrix[row][col] = '-';
                            matrix[row - 1][col] = 'P';
                            row--;
                        } else if (matrix[row - 1][col] == 'X') {
                            matrix[row][col] = '-';
                            matrix[row - 1][col] = 'P';
                            System.out.println("Player escaped the maze. Danger passed!");
                            shouldBreak = true;
                            System.out.println("Player's health: " + health + " units");
                            row--;
                            break;
                        } else if (matrix[row - 1][col] == '-') {
                            matrix[row][col] = '-';
                            matrix[row - 1][col] = 'P';
                            row--;
                        }
                    }
                    break;

                    case "down" :

                    if (row + 1 >= n) {

                    } else {
                        if (matrix[row + 1][col] == 'M') {
                            health -= 40;
                            if (health > 0) {
                                matrix[row + 1][col] = 'P';
                                matrix[row][col] = '-';
                            } else {
                                matrix[row + 1][col] = 'P';
                                matrix[row][col] = '-';
                                shouldBreak = true;
                                if (health < 0) {
                                    health = 0;
                                }
                                System.out.println("Player is dead. Maze over!");
                                System.out.println("Player's health: " + health + " units");
                                break;
                            }
                            row++;
                        } else if (matrix[row + 1][col] == 'H') {
                            health += 15;
                            if (health > 100) {
                                health = 100;
                            }
                            matrix[row][col] = '-';
                            matrix[row + 1][col] = 'P';
                            row++;
                        } else if (matrix[row + 1][col] == 'X') {
                            matrix[row][col] = '-';
                            matrix[row + 1][col] = 'P';
                            System.out.println("Player escaped the maze. Danger passed!");
                            shouldBreak = true;
                            System.out.println("Player's health: " + health + " units");
                            row++;
                            break;
                        } else if (matrix[row + 1][col] == '-') {
                            matrix[row][col] = '-';
                            matrix[row + 1][col] = 'P';
                            row++;
                        }
                    }
                    break;

                    case "left" :

                    if (col - 1 < 0) {

                    } else {
                        if (matrix[row][col - 1] == 'M') {
                            health -= 40;
                            if (health > 0) {
                                matrix[row][col - 1] = 'P';
                                matrix[row][col] = '-';
                            } else {
                                matrix[row][col - 1] = 'P';
                                matrix[row][col] = '-';
                                shouldBreak = true;
                                if (health < 0) {
                                    health = 0;
                                }
                                System.out.println("Player is dead. Maze over!");
                                System.out.println("Player's health: " + health + " units");
                                break;
                            }
                            col--;
                        } else if (matrix[row][col - 1] == 'H') {
                            health += 15;
                            if (health > 100) {
                                health = 100;
                            }
                            matrix[row][col] = '-';
                            matrix[row][col - 1] = 'P';
                            col--;
                        } else if (matrix[row][col - 1] == 'X') {
                            matrix[row][col] = '-';
                            matrix[row][col - 1] = 'P';
                            System.out.println("Player escaped the maze. Danger passed!");
                            shouldBreak = true;
                            System.out.println("Player's health: " + health + " units");
                            col--;
                            break;
                        } else if (matrix[row][col - 1] == '-') {
                            matrix[row][col] = '-';
                            matrix[row][col - 1] = 'P';
                            col--;
                        }
                    }
                    break;

                case "right" :

                    if (col + 1 >= n) {

                    } else {
                        if (matrix[row][col + 1] == 'M') {
                            health -= 40;
                            if (health > 0) {
                                matrix[row][col + 1] = 'P';
                                matrix[row][col] = '-';
                            } else {
                                matrix[row][col + 1] = 'P';
                                matrix[row][col] = '-';
                                shouldBreak = true;
                                if (health < 0) {
                                    health = 0;
                                }
                                System.out.println("Player is dead. Maze over!");
                                System.out.println("Player's health: " + health + " units");
                                break;
                            }
                            col++;
                        } else if (matrix[row][col + 1] == 'H') {
                            health += 15;
                            if (health > 100) {
                                health = 100;
                            }
                            matrix[row][col] = '-';
                            matrix[row][col + 1] = 'P';
                            col++;
                        } else if (matrix[row][col + 1] == 'X') {
                            matrix[row][col] = '-';
                            matrix[row][col + 1] = 'P';
                            System.out.println("Player escaped the maze. Danger passed!");
                            shouldBreak = true;
                            System.out.println("Player's health: " + health + " units");
                            col++;
                            break;
                        } else if (matrix[row][col + 1] == '-') {
                            matrix[row][col] = '-';
                            matrix[row][col + 1] = 'P';
                            col++;
                        }
                    }
                    break;
            }

            if (shouldBreak) {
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

    private static int[] findPlayer(char[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'P') {
                    return new int[] {row, col};
                }
            }
        }

        return null;
    }

    private static void fillMatrix(char[][] matrix, Scanner scanner) {

        for (int row = 0; row < matrix.length; row++) {
            char[] currentRow = scanner.nextLine().toCharArray();
            matrix[row] = currentRow;
        }
    }
}
