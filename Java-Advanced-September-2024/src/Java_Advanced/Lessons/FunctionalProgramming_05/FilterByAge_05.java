package NORMAL_ADVANCED.LESSONS.FunctionalProgramming_05;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class FilterByAge_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, Integer> people = new LinkedHashMap<>();
        int peopleCount = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= peopleCount; i++) {

            String line = scanner.nextLine();
            String name = line.split(", ")[0];
            int age = Integer.parseInt(line.split(", ")[1]);
            people.put(name, age);
        }

        String condition = scanner.nextLine();
        int ageLimit = Integer.parseInt(scanner.nextLine());
        String format = scanner.nextLine();

        Predicate<Integer> agePredicate;
        if (condition.equals("younger")) {
            agePredicate = personAge -> personAge <= ageLimit;
        } else {
            agePredicate = personAge -> personAge >= ageLimit;
        }

        Consumer<Map.Entry<String, Integer>> print;
        if (format.equals("name")){
            print = entry -> System.out.println(entry.getKey());
        } else if (format.equals("age")) {
            print = entry -> System.out.println(entry.getValue());
        } else {
            print = entry -> System.out.println(entry.getKey() + " - " + entry.getValue());
        }

        people.entrySet()
                .stream()
                .filter(entry -> agePredicate.test(entry.getValue()))
                .forEach(print);
    }
}
