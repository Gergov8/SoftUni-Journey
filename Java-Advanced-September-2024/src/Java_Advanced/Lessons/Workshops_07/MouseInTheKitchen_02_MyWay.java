package NORMAL_ADVANCED.LESSONS.Workshops_07;

import java.util.Arrays;
import java.util.Scanner;

public class MouseInTheKitchen_02_MyWay {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] input = Arrays.stream(scanner.nextLine().split(","))
                .mapToInt(Integer::parseInt)
                .toArray();

        char[][] matrix = new char[input[0]][input[1]];
        fillMatrix(matrix, scanner);

        // Намирам кординатите на мишката (Къде в матрицата е М)
        int[] coordinates = findMyCoordinates(matrix);
        int myRow = coordinates[0];
        int myCol = coordinates[1];
        int countCheeses = getCheeseCount(matrix);


        String command = scanner.nextLine(); //up, down, left, right
        while (!command.equals("danger")) {

            // up = row - 1
            // down = row + 1
            // left = col - 1
            // right = col + 1

            int newRow = myRow;
            int newCol = myCol;

            boolean shouldBreak = false;

            switch (command) {
                case "up" :
                    if (myRow - 1 <= input[0] && myRow - 1 >= 0) {
                        if (matrix[myRow - 1][myCol] == '*') {
                            matrix[myRow][myCol] = '*';
                            matrix[myRow - 1][myCol] = 'M';
                            myRow = myRow - 1;
                        }
                        else if (matrix[myRow - 1][myCol] == 'C') {
                            countCheeses--;
                            matrix[myRow][myCol] = '*';
                            matrix[myRow - 1][myCol] = 'M';
                            myRow = myRow - 1;

                            if (countCheeses == 0) {
                                System.out.println("Happy mouse! All the cheese is eaten, good night!");
                                shouldBreak = true;
                            }
                        }
                        else if (matrix[myRow - 1][myCol] == 'T') {
                            System.out.println("Mouse is trapped!");
                            matrix[myRow][myCol] = '*';
                            matrix[myRow - 1][myCol] = 'M';
                            myRow = myRow - 1;
                            shouldBreak = true;
                            break;
                        }
                        else if (matrix[myRow - 1][myCol] == '@') {

                        }

                    } else {
                        System.out.println("No more cheese for tonight!");
                        shouldBreak = true;
                        break;
                    }
                    break;
                case "down" :
                    if (myRow + 1 <= input[0] && myRow + 1 >= 0) {
                        if (matrix[myRow + 1][myCol] == '*') {
                            matrix[myRow][myCol] = '*';
                            matrix[myRow + 1][myCol] = 'M';
                            myRow = myRow + 1;
                        }
                        else if (matrix[myRow + 1][myCol] == 'C') {
                            countCheeses--;
                            matrix[myRow][myCol] = '*';
                            matrix[myRow + 1][myCol] = 'M';
                            myRow = myRow + 1;

                            if (countCheeses == 0) {
                                System.out.println("Happy mouse! All the cheese is eaten, good night!");
                                shouldBreak = true;
                            }
                        }
                        else if (matrix[myRow + 1][myCol] == 'T') {
                            System.out.println("Mouse is trapped!");
                            matrix[myRow][myCol] = '*';
                            matrix[myRow + 1][myCol] = 'M';
                            myRow = myRow + 1;
                            shouldBreak = true;
                            break;
                        }
                        else if (matrix[myRow + 1][myCol] == '@') {

                        }

                    } else {
                        System.out.println("No more cheese for tonight!");
                        shouldBreak = true;
                        break;
                    }
                    break;
                case "left" :
                    if (myCol - 1 <= input[0] && myCol - 1 >= 0) {
                        if (matrix[myRow][myCol - 1] == '*') {
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol - 1] = 'M';
                            myCol = myCol - 1;
                        }
                        else if (matrix[myRow][myCol - 1] == 'C') {
                            countCheeses--;
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol - 1] = 'M';
                            myCol = myCol - 1;

                            if (countCheeses == 0) {
                                System.out.println("Happy mouse! All the cheese is eaten, good night!");
                                shouldBreak = true;
                            }
                        }
                        else if (matrix[myRow][myCol - 1] == 'T') {
                            System.out.println("Mouse is trapped!");
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol - 1] = 'M';
                            myCol = myCol - 1;
                            shouldBreak = true;
                            break;
                        }
                        else if (matrix[myRow][myCol - 1] == '@') {

                        }

                    } else {
                        System.out.println("No more cheese for tonight!");
                        shouldBreak = true;
                        break;
                    }
                    break;
                case "right" :
                    if (myCol + 1 <= input[0] && myCol + 1 >= 0) {
                        if (matrix[myRow][myCol + 1] == '*') {
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol + 1] = 'M';
                            myCol = myCol + 1;
                        }
                        else if (matrix[myCol + 1][myCol] == 'C') {
                            countCheeses--;
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol + 1] = 'M';
                            myCol = myCol + 1;

                            if (countCheeses == 0) {
                                System.out.println("Happy mouse! All the cheese is eaten, good night!");
                                shouldBreak = true;
                            }
                        }
                        else if (matrix[myRow][myCol + 1] == 'T') {
                            System.out.println("Mouse is trapped!");
                            matrix[myRow][myCol] = '*';
                            matrix[myRow][myCol + 1] = 'M';
                            myCol = myCol + 1;
                            shouldBreak = true;
                            break;
                        }
                        else if (matrix[myRow][myCol + 1] == '@') {

                        }

                    } else {
                        System.out.println("No more cheese for tonight!");
                        shouldBreak = true;
                        break;
                    }
                    break;
            }
            if (shouldBreak) {
                break;
            }
            command = scanner.nextLine();
        }
        if (command.equals("danger") && countCheeses > 0) {
            System.out.println("Mouse will come back later!");
        }
        printMouseMatrix(matrix);
    }

    private static void printMouseMatrix(char[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col]);
            }
            System.out.println();
        }
    }

    private static int getCheeseCount(char[][] matrix) {

        int count = 0;

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'C') {
                    count++;
                }
            }
        }
        return count;
    }

    private static int[] findMyCoordinates(char[][] matrix) {

        // Обхождаме всеки ред и колона и ги връщаме в масив
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'M') {
                    return new int[]{row, col};
                }
            }
        }
        return null;
    }

    private static void fillMatrix(char[][] matrix, Scanner scanner) {
        //**M**
        //T@@**
        //CC@**
        //**@@*
        //**CC*
        for (int row = 0; row < matrix.length; row++) {
            char[] currentRow = scanner.nextLine().toCharArray();
            matrix[row] = currentRow;
        }
    }
}
