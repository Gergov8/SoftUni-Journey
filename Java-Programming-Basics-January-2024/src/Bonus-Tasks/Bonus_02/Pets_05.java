package dop.Dop_02;

import java.util.Scanner;

public class Pets_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countDays = Integer.parseInt(scanner.nextLine());
        int foodSheLeft = Integer.parseInt(scanner.nextLine());
        double dogEat = Double.parseDouble(scanner.nextLine());
        double catEat = Double.parseDouble(scanner.nextLine());
        double turtleEat = Double.parseDouble(scanner.nextLine()) / 1000;


        double allEat = dogEat + catEat + turtleEat;
        double allNeeded = countDays * allEat;

        if (allNeeded <= foodSheLeft) {
                System.out.printf("%.0f kilos of food left.", Math.floor(Math.abs(foodSheLeft - allNeeded)));
            } else {
                System.out.printf("%.0f more kilos of food are needed.", Math.ceil(Math.abs(foodSheLeft - allNeeded)));
            }
    }
}
