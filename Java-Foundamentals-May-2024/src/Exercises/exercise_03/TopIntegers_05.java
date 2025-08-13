package Exercises.exercise_03;

import java.util.Arrays;
import java.util.Scanner;

public class TopIntegers_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < numbers.length; i++) {

            if (i == numbers.length - 1) {
                System.out.println(numbers[i]);
                break;
            }

            boolean isTop = true;
            int currentNum = numbers[i];

            for (int j = i + 1; j < numbers.length; j++) {
                int nextNum = numbers[j];

                if (nextNum >= currentNum) {
                    isTop = false;
                    break;
                }
            }

            if (isTop) {
                System.out.print(currentNum + " ");
            }
        }
    }
}
