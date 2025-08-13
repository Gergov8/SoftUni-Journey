package uprajneniq.Upr_03;

import java.util.Scanner;

public class NewHouse_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String flowersType = scanner.nextLine();
        int flowerCount = Integer.parseInt(scanner.nextLine());
        double budget = Double.parseDouble(scanner.nextLine());

        double totalSum = 0;
        switch (flowersType)
        {
            case "Roses" :

                totalSum = flowerCount * 5;

                if(flowerCount > 80) {
                    totalSum = totalSum * 0.90;
                }
                break;
            case "Dahlias" :

                totalSum = 3.80 * flowerCount;

                if(flowerCount > 90) {
                    totalSum = totalSum * 0.85;
                }
                break;
            case "Tulips" :

                totalSum = 2.80 * flowerCount;

                if(flowerCount > 80) {
                    totalSum = totalSum * 0.85;
                }
                break;
            case "Narcissus" :

                totalSum = 3 * flowerCount;

                if(flowerCount < 120) {
                    totalSum = totalSum * 1.15;
                }
                break;
            case "Gladiolus" :

                totalSum = 2.50 * flowerCount;

                if(flowerCount < 80) {
                    totalSum = totalSum * 1.20;
                }
                break;
        }

        double leftNeed = Math.abs(budget - totalSum);

        if(budget >= totalSum) {
            System.out.printf("Hey, you have a great garden with %d %s and %.2f leva left.", flowerCount, flowersType, leftNeed);
        } else {
            System.out.printf("Not enough money, you need %.2f leva more.", leftNeed);
        }
    }
}
