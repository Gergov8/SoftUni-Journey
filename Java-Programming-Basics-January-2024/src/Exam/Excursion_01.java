package EXAM;

import java.util.Scanner;

public class Excursion_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countPeople = Integer.parseInt(scanner.nextLine());
        int countSleeps = Integer.parseInt(scanner.nextLine());
        int countMapsTransport = Integer.parseInt(scanner.nextLine());
        int countMuseumTickets = Integer.parseInt(scanner.nextLine());

        double priceForSleep = 20;
        double priceMap = 1.60;
        double priceTicket = 6;

        double totalPriceSleeps = countSleeps * priceForSleep;
        double totalPriceMaps = countMapsTransport * priceMap;
        double totalPriceTicket = countMuseumTickets * priceTicket;

        double totalPriceForOne = totalPriceMaps + totalPriceSleeps + totalPriceTicket;

        double totalPriceForAll = totalPriceForOne * countPeople;

        double totalForTodo = totalPriceForAll + (totalPriceForAll * 0.25);

        System.out.printf("%.2f", totalForTodo);
    }
}
