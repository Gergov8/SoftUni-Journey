package Exercises.exercise_07_AssociativeArray.Orders_03;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Orders_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String, Double> nameAndDataMap = new LinkedHashMap<>();
        Map<String, Integer> priceAndQuantityMap = new HashMap<>();

        String productData = scanner.nextLine();

        while (!productData.equals("buy")) {

            String[] productParts = productData.split(" ");
            String productName = productParts[0];
            double productPrice = Double.parseDouble(productParts[1]);
            int productQuantity = Integer.parseInt(productParts[2]);

            if (!nameAndDataMap.containsKey(productName)) {
                double totalPrice = productPrice * productQuantity;
                nameAndDataMap.put(productName, totalPrice);
                priceAndQuantityMap.put(productName, productQuantity);
            } else {
                double newQuantity = priceAndQuantityMap.get(productName) + productQuantity;
                double newTotalPrice = productPrice * newQuantity;
                nameAndDataMap.put(productName, newTotalPrice);
            }

            productData = scanner.nextLine();
        }

        for (Map.Entry<String, Double> entry: nameAndDataMap.entrySet()) {
            System.out.printf("%s -> %.2f%n", entry.getKey(), entry.getValue());
        }
    }
}
