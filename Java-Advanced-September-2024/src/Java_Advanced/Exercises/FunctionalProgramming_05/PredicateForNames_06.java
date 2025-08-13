package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class PredicateForNames_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        List<String> words = Arrays.stream(scanner.nextLine().split(" "))
                .toList();

        Predicate<String> isRightLength = strings -> strings.length() <= n;
        Consumer<String> print = word -> System.out.println(word);

        words.stream()
                .filter(isRightLength)
                .forEach(print);
    }
}
