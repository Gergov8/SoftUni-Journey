package Exercises.Exercise_09_REGEX;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Furniture_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String regex = ">>(?<furniture>[A-Za-z]+)<<(?<price>\\d+\\.?\\d*)\\!(?<quantity>\\d+)";

        String input = scanner.nextLine();

        List<String> furnitureName = new ArrayList<>();

        double totalPrice = 0;
        while (!input.equals("Purchase")){
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(input);

            if (matcher.find()) {
                String furniture = matcher.group("furniture");
                double price = Double.parseDouble(matcher.group("price"));
                double quantity = Integer.parseInt(matcher.group("quantity"));

                furnitureName.add(furniture);
                totalPrice += price * quantity;

            }
            input = scanner.nextLine();
        }

        System.out.printf("Bought furniture:%n");

        for (String result:furnitureName) {
            System.out.printf("%s%n", result);

        }
        System.out.printf("Total money spend: %.2f",totalPrice);
    }
}
