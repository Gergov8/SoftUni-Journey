package Lessons.Lessons_07_AssociativeArrays;

import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;

public class CountRealNumbers_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Double> numbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Double::parseDouble).collect(Collectors.toList());

        Map<Double, Integer> numbersMap = new TreeMap<>();


        for (double num : numbers) {
            if (!numbersMap.containsKey(num)) {
                // tova e purvoto sreshtane na kliucha
                numbersMap.put(num, 1);
            } else {
                numbersMap.put(num, numbersMap.get(num) + 1);
            }
        }

        for (Map.Entry<Double, Integer> entry: numbersMap.entrySet()) {
            System.out.printf("%.0f -> %d%n", entry.getKey(), entry.getValue());
        }
    }
}
