package uroci.TestPodgotovka_urok_07;

import java.util.Scanner;

public class FamilyTrip_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double budgetDecided = Double.parseDouble(scanner.nextLine());
        int countSleeps = Integer.parseInt(scanner.nextLine());
        double priceForSleep = Double.parseDouble(scanner.nextLine());
        int percentDopBudget = Integer.parseInt(scanner.nextLine());

        if (countSleeps > 7) {
            priceForSleep = priceForSleep - (priceForSleep * 0.05);
        }

        double totalForSleep = priceForSleep * countSleeps;
        double percent = percentDopBudget / 100.00;

        double totalPrice = totalForSleep + (budgetDecided * percent);

        double diff = Math.abs(totalPrice - budgetDecided);

        if (totalPrice <= budgetDecided) {
            System.out.printf("Ivanovi will be left with %.2f leva after vacation.", diff);
        } else {
            System.out.printf("%.2f leva needed", diff);
        }
    }
}
