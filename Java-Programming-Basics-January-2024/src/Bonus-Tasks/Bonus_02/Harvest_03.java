package dop.Dop_02;

import java.util.Scanner;

public class Harvest_03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int sqm = Integer.parseInt(scanner.nextLine());
        double grapeQqm = Double.parseDouble(scanner.nextLine());
        int reql = Integer.parseInt(scanner.nextLine());
        int workers = Integer.parseInt(scanner.nextLine());
        double grapeTotal = sqm*grapeQqm*0.40;
        double wine = grapeTotal/2.5;

        if (reql>wine){
            System.out.printf("It will be a tough winter! More %.0f liters wine needed.", Math.floor(reql-wine));
        }
        else {
            System.out.printf("Good harvest this year! Total wine: %.0f liters.%n",Math.floor(wine));
            System.out.printf("%.0f liters left -> %.0f liters per person.",
                    Math.ceil(wine-reql),
                    Math.ceil((wine-reql)/workers));
        }


    }
}
