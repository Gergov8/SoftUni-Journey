package Exercises.exercise_03;

import java.util.Scanner;

public class ZigZagArrays_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        int[] firstArray = new int[n];
        int[] secondArray = new int[n];

        for (int row = 1; row <= n; row++) {

            String input = scanner.nextLine();
            String[] numbers = input.split(" ");
            int firstNum = Integer.parseInt(numbers[0]);
            int secondNum = Integer.parseInt(numbers[1]);
            if (row % 2 != 0) {
                firstArray[row - 1] = firstNum;
                secondArray[row - 1] = secondNum;
            } else {
                firstArray[row - 1] = secondNum;
                secondArray[row - 1] = firstNum;
            }
        }
        for (int number : firstArray) {
            System.out.print(number + " ");
        }
        System.out.println(" ");
        for (int number : secondArray) {
            System.out.print(number + " ");
        }
    }
}
