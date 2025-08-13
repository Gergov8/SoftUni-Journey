package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CountRealNumbers_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] values = Arrays.stream(scanner.nextLine().split("\\s+"))
                .mapToDouble(Double::parseDouble)
                .toArray();

        Map<Double, Integer> numberOccurrences = new LinkedHashMap<>();

        for (double value : values) {

            // VARIANT 1
            if (!numberOccurrences.containsKey(value)) {
                numberOccurrences.put(value, 1);
            } else {
                numberOccurrences.put(value, numberOccurrences.get(value) + 1);
            }

            // VARIANT 2
            numberOccurrences.putIfAbsent(value, 0);
            numberOccurrences.put(value, numberOccurrences.get(value) + 1);
        }

        for (Map.Entry<Double, Integer> entry : numberOccurrences.entrySet()) {
            System.out.printf("%.1f -> %d%n", entry.getKey(), entry.getValue());
        }
    }
}
