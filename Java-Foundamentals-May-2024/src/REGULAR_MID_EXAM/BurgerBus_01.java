package REGULAR_MID_EXAM;

import java.util.Scanner;

public class BurgerBus_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int citiesCount = Integer.parseInt(scanner.nextLine());

        double profit = 0;
        double totalProfit = 0;
        for (int i = 1; i <= citiesCount; i++) {
            String cityName = scanner.nextLine();
            double income = Double.parseDouble(scanner.nextLine());
            double expenses = Double.parseDouble(scanner.nextLine());

            if (i % 5 == 0) {
                income = income - (income * 0.1);
            } else if (i % 3 == 0) {
                expenses = expenses + (expenses * 0.5);
            }
            profit = income - expenses;
            totalProfit += profit;

            System.out.printf("In %s Burger Bus earned %.2f leva.%n", cityName, profit);
        }
        System.out.printf("Burger Bus total profit: %.2f leva.", totalProfit);
    }
}
