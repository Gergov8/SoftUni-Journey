package Exercises.exercise_03;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotation_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int swaps = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < numbers.length; i++) {

            for (int j = 0; j <= swaps; j++) {

                int firstNum = numbers[i];
                int secondNum = numbers[numbers.length - 1];

                numbers[numbers.length - 1] = secondNum;
                numbers[i] = firstNum;

                System.out.println(numbers[i]);

            }

        }

    }
}
