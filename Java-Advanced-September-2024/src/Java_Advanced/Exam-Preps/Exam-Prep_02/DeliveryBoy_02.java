package NORMAL_ADVANCED.EXAM_PREPARATION_03;

import java.util.Arrays;
import java.util.Scanner;

public class DeliveryBoy_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] inputDimensions = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int n = inputDimensions[0];
        int m = inputDimensions[1];

        char[][] matrix = new char[n][m];

        fillMatrix(matrix, scanner);

        int[] deliveryBoyCoordinates = findMyPosition(matrix);

        int row = deliveryBoyCoordinates[0];
        int col = deliveryBoyCoordinates[1];

    }

    private static int[] findMyPosition(char[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == 'B') {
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
