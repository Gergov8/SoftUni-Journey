package dop.EXAMCHE_01;

import java.util.Scanner;

public class AgencyProfit_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String company = scanner.nextLine();
        int ticketsForAdults = Integer.parseInt(scanner.nextLine());
        int ticketsForKids = Integer.parseInt(scanner.nextLine());
        double netWorthAdult = Double.parseDouble(scanner.nextLine());
        double taxService = Double.parseDouble(scanner.nextLine());

        double priceKid = netWorthAdult - (netWorthAdult * 0.7);

        double priceAdultService = netWorthAdult + taxService;
        double priceKidService = priceKid + taxService;

        double totalPrice = (ticketsForAdults * priceAdultService) + (ticketsForKids * priceKidService);

        double winPrice = totalPrice * 0.2;

        System.out.printf("The profit of your agency from %s tickets is %.2f lv.", company, winPrice);
    }
}
