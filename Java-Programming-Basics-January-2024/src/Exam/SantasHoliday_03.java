package EXAM;

import java.util.Scanner;

public class SantasHoliday_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int days = Integer.parseInt(scanner.nextLine());
        String typeOfRoom = scanner.nextLine();
        String review = scanner.nextLine();

        int sleeps = days - 1;

        double price = 0;
        if (typeOfRoom.equals("room for one person")) {
            price = 18.00;
        } else if (typeOfRoom.equals("apartment")) {
            price = 25.00;
        } else if (typeOfRoom.equals("president apartment")) {
            price = 35.00;
        }

        double priceForSleeps = sleeps * price;

        double discount = 0;
        if (typeOfRoom.equals("apartment")) {
            if (days <= 10) {
                discount = priceForSleeps - (priceForSleeps * 0.3);
            } else if (days > 10 && days <= 15) {
                discount = priceForSleeps - (priceForSleeps * 0.35);
            } else if (days > 15) {
                discount = priceForSleeps - (priceForSleeps * 0.5);
            }
        } else if (typeOfRoom.equals("president apartment")) {
            if (days <= 10) {
                discount = priceForSleeps - (priceForSleeps * 0.1);
            } else if (days > 10 && days <= 15) {
                discount = priceForSleeps - (priceForSleeps * 0.15);
            } else if (days > 15) {
                discount = priceForSleeps - (priceForSleeps * 0.2);
            }
        } else if (typeOfRoom.equals("room for one person")) {
            discount = priceForSleeps;
        }

        double totalPrice = 0;
        if (review.equals("positive")) {
            totalPrice = discount + (discount * 0.25);
        } else if (review.equals("negative")) {
            totalPrice = discount - (discount * 0.1);
        }

        System.out.printf("%.2f", totalPrice);

    }
}
