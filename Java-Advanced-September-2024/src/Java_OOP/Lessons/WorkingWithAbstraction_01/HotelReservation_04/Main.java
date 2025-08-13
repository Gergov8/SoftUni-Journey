package JAVA_OOP.LESSONS.WorkingWithAbstraction_01.HotelReservation_04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] data = scanner.nextLine().split(" ");

        double pricePerDay = Double.parseDouble(data[0]);
        int numberOfDays = Integer.parseInt(data[1]);
        Seasons seasons = Seasons.valueOf(data[2]);
        TypeDiscounts discounts = TypeDiscounts.valueOf(data[3]);

        System.out.printf("%.2f", PriceCalculator.calculatePrice(pricePerDay, numberOfDays, seasons, discounts));
    }
}
