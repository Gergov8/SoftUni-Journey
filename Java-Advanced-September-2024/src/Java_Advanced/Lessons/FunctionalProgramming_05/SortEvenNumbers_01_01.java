package NORMAL_ADVANCED.LESSONS.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SortEvenNumbers_01_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> evenNimbers = Arrays.stream(scanner.nextLine().split(", "))
                .map(text -> Integer.parseInt(text))
                .filter(number -> number % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(evenNimbers.toString().replaceAll("\\[", "").replaceAll("]", ""));
        Collections.sort(evenNimbers);
        System.out.println(evenNimbers.toString().replaceAll("\\[", "").replaceAll("]", ""));
    }
}
