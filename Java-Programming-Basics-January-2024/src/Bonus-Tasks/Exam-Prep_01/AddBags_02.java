package dop.EXAMCHE_01;

import java.util.Scanner;

public class AddBags_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double priceOver20kg = Double.parseDouble(scanner.nextLine());
        double bagsKg = Double.parseDouble(scanner.nextLine());
        int daysToFly = Integer.parseInt(scanner.nextLine());
        int countBags = Integer.parseInt(scanner.nextLine());

        double priceForABag = 0;
        if (bagsKg < 10) {
            priceForABag = priceOver20kg / 5;
        } else if (bagsKg >= 10 && bagsKg <= 20) {
            priceForABag = priceOver20kg / 2;
        } else {
            priceForABag = priceOver20kg;
        }

        double finalPriceForABag = 0;
        if (daysToFly < 7) {
            finalPriceForABag = priceForABag + (priceForABag * 0.4);
        } else if (daysToFly >= 7 && daysToFly <= 30) {
            finalPriceForABag = priceForABag + (priceForABag * 0.15);
        } else {
            finalPriceForABag = priceForABag + (priceForABag * 0.1);
        }

        double totalPrice = finalPriceForABag * countBags;

        System.out.printf("The total price of bags is: %.2f lv.", totalPrice);
    }
}
