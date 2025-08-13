package NORMAL_ADVANCED.LESSONS.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

public class CountUppercaseWords_03 {
    public static void main(String[] args) {

        Scanner scaner = new Scanner(System.in);

        Predicate<String> startWithUppercase = word -> Character.isUpperCase(word.charAt(0));
        List<String> words = Arrays.stream(scaner.nextLine().split(" ")).filter(startWithUppercase)
                .toList();

        System.out.println(words.size());
        words.forEach(word -> System.out.println(word));
    }
}
