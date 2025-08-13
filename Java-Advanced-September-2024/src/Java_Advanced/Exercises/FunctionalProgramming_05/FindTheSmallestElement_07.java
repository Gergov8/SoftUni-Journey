package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;

public class FindTheSmallestElement_07 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Function<List<Integer>, Integer> smallestElement = a -> {

            int minNum = Integer.MAX_VALUE;
            for (int number : a) {
                if (minNum > number) {
                    minNum = number;
                }
            }

            return a.lastIndexOf(minNum);
        };

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split("\\s+"))
                .map(Integer::parseInt)
                .toList();

        int smallestNumber = smallestElement.apply(numbers);
        System.out.println(smallestNumber);
    }
}
