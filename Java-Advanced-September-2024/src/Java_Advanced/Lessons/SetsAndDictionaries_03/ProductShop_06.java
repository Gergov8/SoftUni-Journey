package NORMAL_ADVANCED.LESSONS.SetsAndDictionaries_03;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class ProductShop_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Map<String,LinkedHashMap<String, Double>> shopInfo = new TreeMap<>();

        String input = scanner.nextLine();
        while (!input.equals("Revision")) {

            String[] inputParts = input.split(", ");
            String shop = inputParts[0];
            String product = inputParts[1];
            Double price = Double.parseDouble(inputParts[2]);

            shopInfo.putIfAbsent(shop, new LinkedHashMap<>());

            Map<String, Double> productInformation = shopInfo.get(shop);
            productInformation.putIfAbsent(product, price);



            input = scanner.nextLine();
        }

        for (Map.Entry<String, LinkedHashMap<String, Double>> entry : shopInfo.entrySet()) {

            System.out.println(entry.getKey() + "->");

            Map<String, Double> productInformation = entry.getValue();
            for (Map.Entry<String, Double> productPriceEntry : productInformation.entrySet()) {
                System.out.printf("Product: %s, Price: %.1f%n", productPriceEntry.getKey(), productPriceEntry.getValue());

            }
        }
    }
}
