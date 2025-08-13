package EXAM;

import java.util.Scanner;

public class DeerOfSanta_02 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int daysGone = Integer.parseInt(scanner.nextLine());
        int leftFoodInKg = Integer.parseInt(scanner.nextLine());
        double foodForFirstDeer = Double.parseDouble(scanner.nextLine());
        double foodForSecondDeer = Double.parseDouble(scanner.nextLine());
        double foodForThirdDeer = Double.parseDouble(scanner.nextLine());

        double totalFirstDeer = foodForFirstDeer * daysGone;
        double totalSecondDeer = foodForSecondDeer * daysGone;
        double totalThirdDeer = foodForThirdDeer * daysGone;

        double neededFood = totalSecondDeer + totalFirstDeer + totalThirdDeer;

        double diff = Math.abs(neededFood - leftFoodInKg);

        if (neededFood < leftFoodInKg) {
            System.out.printf("%.0f kilos of food left.", Math.floor(diff));
        } else {
            System.out.printf("%.0f more kilos of food are needed.", Math.ceil(diff));
        }

    }
}
