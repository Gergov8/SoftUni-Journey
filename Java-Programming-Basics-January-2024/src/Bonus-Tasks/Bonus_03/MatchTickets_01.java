package dop.Dop_03;

import java.util.Scanner;

public class MatchTickets_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double budget = Double.parseDouble(scanner.nextLine());
        String category = scanner.nextLine();
        int countPeople = Integer.parseInt(scanner.nextLine());

        double price = 0;
        if (category.equals("Normal")) {
            price = 249.99 * countPeople;
        } else if (category.equals("VIP")) {
            price = 499.99 * countPeople;
        }
         double transportPrice = 0;
        if (countPeople >= 1 && countPeople <= 4) {
            transportPrice = budget * 0.75;
        } else if (countPeople >= 6 && countPeople <= 9) {
            transportPrice = budget * 0.60;
        } else if (countPeople >= 10 && countPeople <= 24) {
            transportPrice = budget * 0.50;
        } else if (countPeople >= 25 && countPeople <= 49) {
            transportPrice = budget * 0.40;
        } else if (countPeople > 50) {
            transportPrice = budget * 0.25;
        }

        double allCost = price + transportPrice;

        if (budget >= allCost) {
            System.out.printf("Yes! You have %.2f leva left.", Math.abs(budget - allCost));
        } else {
            System.out.printf("Not enough money! You need %.2f leva.", Math.abs(budget - allCost));
        }
    }
}
