package NORMAL_ADVANCED.EXAAAM;

import java.util.Scanner;

public class CounterTerroristMission {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read dimensions
        String[] dimensions = scanner.nextLine().split(", ");
        int rows = Integer.parseInt(dimensions[0]);
        int cols = Integer.parseInt(dimensions[1]);

        // Read map
        char[][] matrix = new char[rows][cols];
        int ctRow = -1, ctCol = -1;
        int bombRow = -1, bombCol = -1;

        for (int i = 0; i < rows; i++) {
            String line = scanner.nextLine();
            matrix[i] = line.toCharArray();
            if (line.contains("C")) {
                ctRow = i;
                ctCol = line.indexOf('C');
            }
            if (line.contains("B")) {
                bombRow = i;
                bombCol = line.indexOf('B');
            }
        }

        int timeLeft = 16; // 16 seconds to complete the mission
        boolean bombDefused = false;
        boolean ctAlive = true;

        String command;
        while (timeLeft > 0 && ctAlive && !bombDefused) {
            command = scanner.nextLine();

            // Move counter-terrorist based on the command
            switch (command) {
                case "left":
                    if (ctCol - 1 >= 0) ctCol--;
                    timeLeft--;
                    break;
                case "right":
                    if (ctCol + 1 < cols) ctCol++;
                    timeLeft--;
                    break;
                case "up":
                    if (ctRow - 1 >= 0) ctRow--;
                    timeLeft--;
                    break;
                case "down":
                    if (ctRow + 1 < rows) ctRow++;
                    timeLeft--;
                    break;
                case "defuse":
                    if (ctRow == bombRow && ctCol == bombCol) {
                        if (timeLeft >= 4) {
                            timeLeft -= 4;
                            bombDefused = true;
                            matrix[bombRow][bombCol] = 'D'; // Mark bomb defused
                        } else {
                            timeLeft = 0;
                        }
                    } else {
                        timeLeft -= 2; // Defuse at wrong position costs 2 seconds
                    }
                    break;
            }

            if (matrix[ctRow][ctCol] == 'T') {
                matrix[ctRow][ctCol] = '*';
                ctAlive = false;
            }
        }

        // Output the results
        if (!ctAlive) {
            System.out.println("Terrorists win!");
        } else if (bombDefused) {
            System.out.println("Counter-terrorist wins!");
            System.out.printf("Bomb has been defused: %d second/s remaining.%n", timeLeft);
        } else {
            System.out.println("Terrorists win!");
            System.out.println("Bomb was not defused successfully!");
            System.out.printf("Time needed: %d second/s.%n", 4);
        }

        matrix[ctRow][ctCol] = 'C';
        for (char[] row : matrix) {
            System.out.println(row);
        }
    }
}

