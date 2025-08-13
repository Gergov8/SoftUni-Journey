package Exercises.exercise_07_AssociativeArray;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AMinerTask_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, Integer> resourceQuantity = new LinkedHashMap<>();

        String typeMine = scanner.nextLine();
        int quantity = Integer.parseInt(scanner.nextLine());

        while (!typeMine.equals("stop")) {

            if (!resourceQuantity.containsKey(typeMine)) {
                resourceQuantity.put(typeMine, quantity);
            } else {
                int currentValue = resourceQuantity.get(typeMine);
                resourceQuantity.put(typeMine, quantity + currentValue);
            }


            typeMine = scanner.nextLine();
            if (typeMine.equals("stop")) {
                break;
            }
            quantity = Integer.parseInt(scanner.nextLine());
        }

        for (Map.Entry<String, Integer> entry: resourceQuantity.entrySet()){
            System.out.printf("%s -> %d%n", entry.getKey(), entry.getValue());
        }

    }
}
