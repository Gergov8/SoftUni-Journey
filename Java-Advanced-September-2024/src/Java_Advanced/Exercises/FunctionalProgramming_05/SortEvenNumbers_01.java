package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public class SortEvenNumbers_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Consumer<String> print = string -> System.out.println(string);

        Arrays.stream(scanner.nextLine().split(" ")).forEach(print);
    }
}
