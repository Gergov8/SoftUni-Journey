package NORMAL_ADVANCED.LESSONS.FunctionalProgramming_05;

import java.util.*;

public class SortEvenNumbers_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(", ")).map(text -> Integer.parseInt(text)).toList();
        List<Integer> even = new ArrayList<>();

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                even.add(number);
            }
        }

        printEvenNumbers(even);

        Collections.sort(even);

        printEvenNumbers(even);
    }

    private static void printEvenNumbers(List<Integer> even) {
        for (Integer evenNums : even) {
            System.out.print(evenNums + " ");
        }
        System.out.println();
    }
}
