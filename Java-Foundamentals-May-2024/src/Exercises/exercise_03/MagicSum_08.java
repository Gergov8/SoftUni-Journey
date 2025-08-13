package Exercises.exercise_03;

import java.util.Arrays;
import java.util.Scanner;

public class MagicSum_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        int num = Integer.parseInt(scanner.nextLine());

        for (int pos = 0; pos < numbers.length; pos++) {
            int currentNum = numbers[pos];

            for (int nextPos = 0; nextPos < numbers.length; nextPos++) {
                int nextNum = numbers[nextPos];
                if (currentNum + nextNum == num) {
                    System.out.println( currentNum + " " + + nextNum);
            }

        }
    }
    }
}
