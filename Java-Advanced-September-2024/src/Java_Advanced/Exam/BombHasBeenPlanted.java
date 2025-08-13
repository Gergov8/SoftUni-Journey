package NORMAL_ADVANCED.EXAAAM;

import java.util.Arrays;
import java.util.Scanner;

public class BombHasBeenPlanted {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] input = Arrays.stream(scanner.nextLine().split(", "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int n = input[0];
        int m = input[1];

        char[][] matrix = new char[n][m];

        fillMatrix(matrix, scanner);

        int[] counterTerroristCoordinates = findCounterTerrorist(matrix);

        int ctRow = counterTerroristCoordinates[0];
        int ctCol = counterTerroristCoordinates[1];

        int[] bombCoordinates = findBomb(matrix);

        int bombRow = bombCoordinates[0];
        int bombCol = bombCoordinates[1];


        int timeLeft = 16;
        boolean bombDefused = false;
        boolean ctAlive = true;

        while (timeLeft > 0 && ctAlive && !bombDefused) {
            String command = scanner.nextLine();

            switch (command) {
                case "left":
                    if (ctCol - 1 >= 0) ctCol--;
                    timeLeft--;
                    break;
                case "right":
                    if (ctCol + 1 < m) ctCol++;
                    timeLeft--;
                    break;
                case "up":
                    if (ctRow - 1 >= 0) ctRow--;
                    timeLeft--;
                    break;
                case "down":
                    if (ctRow + 1 < n) ctRow++;
                    timeLeft--;
                    break;
                case "defuse":
                    if (ctRow == bombRow && ctCol == bombCol) {
                        if (timeLeft >= 4) {
                            timeLeft -= 4;
                            bombDefused = true;
                            matrix[bombRow][bombCol] = 'D';
                        } else {
                            timeLeft -= 4;
                            matrix[bombRow][bombCol] = 'X';
                        }
                    } else {
                        timeLeft -= 2;
                    }
                    break;
            }

            if (matrix[ctRow][ctCol] == 'T') {
                matrix[ctRow][ctCol] = '*';
                ctAlive = false;
            }
        }


        if (!ctAlive) {
            System.out.println("Terrorists win!");
        } else if (bombDefused) {
            System.out.println("Counter-terrorist wins!");
            System.out.printf("Bomb has been defused: %d second/s remaining.%n", timeLeft);
        } else {
            System.out.println("Terrorists win!");
            System.out.println("Bomb was not defused successfully!");
            System.out.printf("Time needed: %d second/s.%n", Math.abs(timeLeft));
        }

        printMatrix(matrix);
    }

    private static void printMatrix(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            System.out.println(matrix[row]);
        }
    }

    private static int[] findBomb(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'B') {
                    return new int[]{row, col};
                }
            }
        }
        return null;
    }

    private static int[] findCounterTerrorist(char[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'C') {
                    return new int[]{row, col};
                }
            }
        }


        return null;
    }

    private static void fillMatrix(char[][] matrix, Scanner scanner) {
        for (int row = 0; row < matrix.length; row++) {
            char[] currentLine = scanner.nextLine().toCharArray();
            matrix[row] = currentLine;
        }
    }
}
