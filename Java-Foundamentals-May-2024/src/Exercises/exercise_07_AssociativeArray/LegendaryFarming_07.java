package Exercises.exercise_07_AssociativeArray;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LegendaryFarming_07 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, Integer> legendaryMats = new LinkedHashMap<>();
        legendaryMats.put("shards", 0);
        legendaryMats.put("fragments", 0);
        legendaryMats.put("motes", 0);
        Map<String, Integer> junk = new LinkedHashMap<>();

        boolean legendaryItemMax = false;

        while (!legendaryItemMax) {

            String input = scanner.nextLine();
            String[] inputData = input.split(" ");

            for (int i = 0; i <= inputData.length - 1; i += 2) {
                String typeOfMats = inputData[i + 1].toLowerCase();
                int quantity = Integer.parseInt(inputData[i]);
                if (typeOfMats.equals("shards") || typeOfMats.equals("fragments") || typeOfMats.equals("motes")) {
                    int currentQuantity = legendaryMats.get(typeOfMats);
                    legendaryMats.put(typeOfMats, quantity + currentQuantity);
                } else {
                    if (!junk.containsKey(typeOfMats)) {
                        junk.put(typeOfMats, quantity);
                    } else {
                        int currentQuantity = junk.get(typeOfMats);
                        junk.put(typeOfMats, currentQuantity + quantity);
                    }
                }


                for (Map.Entry<String, Integer> entry: legendaryMats.entrySet()){
                    if (entry.getValue() >= 250) {
                        legendaryItemMax = true;
                        if (entry.getKey().equals("shards")) {
                            System.out.println("Shadowmourne obtained!");
                        } else if (entry.getKey().equals("fragments")) {
                            System.out.println("Valanyr obtained!");
                        } else if (entry.getKey().equals("motes")) {
                            System.out.println("Dragonwrath obtained!");
                        }
                        int remainingMats = entry.getValue() - 250;
                        legendaryMats.put(typeOfMats, remainingMats);
                    }
                }
                if (legendaryItemMax){
                    break;

                }
            }
        }

         legendaryMats.entrySet().forEach(stringListEntry -> {
                     System.out.println(stringListEntry.getKey() + ": " + stringListEntry.getValue());
                 });
         junk.entrySet().forEach(stringListEntry -> {
                     System.out.println(stringListEntry.getKey() + ": " + stringListEntry.getValue());
                 });
    }
}