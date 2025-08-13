package NORMAL_ADVANCED.EXERCISES.FunctionalProgramming_05;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public class AppliedArithmetic_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .toList();

        Function<List<Integer>, List<Integer>> add = list -> list.stream()
                .map(n -> n + 1)
                .toList();

        Function<List<Integer>, List<Integer>> multiply = list -> list.stream()
                .map(n -> n * 2)
                .toList();

        Function<List<Integer>, List<Integer>> subtract = list -> list.stream()
                .map(n -> n - 1)
                .toList();

        Consumer<List<Integer>> print = list -> list.forEach(n -> System.out.print(n + " "));

        String line = scanner.nextLine();

        while (!"end".equals(line)) {
            switch (line)  {
                case "add":
                    numbers = add.apply(numbers);
                    break;
                case "multiply" :
                    numbers = multiply.apply(numbers);
                    break;
                case "subtract" :
                    numbers = subtract.apply(numbers);
                    break;
                case "print" :
                    print.accept(numbers);
                    System.out.println();
                    break;
            }
            line = scanner.nextLine();
        }
    }
}
