package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.function.Function;

public class CustomMinFunction_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Function<Integer[], Integer> smallestNum = arr -> {

            int minNumber = Integer.MAX_VALUE;
            for (Integer number : arr) {
                if (minNumber > number) {
                    minNumber = number;
                }
            }
            return minNumber;
        };

        Integer[] numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .toArray(Integer[]::new);

        int smallestNumbers = smallestNum.apply(numbers);
        System.out.println(smallestNumbers);
    }
}
