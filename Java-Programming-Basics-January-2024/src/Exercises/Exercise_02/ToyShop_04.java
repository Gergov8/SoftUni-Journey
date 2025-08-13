package uprajneniq.Upr_02;

import java.util.Scanner;

public class ToyShop_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double tripPrice = Double.parseDouble(scanner.nextLine());
        int puzzleCount = Integer.parseInt(scanner.nextLine());
        int talkingCount = Integer.parseInt(scanner.nextLine());
        int bearsCount = Integer.parseInt(scanner.nextLine());
        int minionsCount = Integer.parseInt(scanner.nextLine());
        int trucksCount = Integer.parseInt(scanner.nextLine());

        int toysCount = puzzleCount + talkingCount + bearsCount + minionsCount + trucksCount;
        double totalSum = puzzleCount * 2.60 + talkingCount * 3 + bearsCount * 4.10 + minionsCount * 8.20 + trucksCount * 2;

        double discount = 0;
        if(toysCount > 50) {
            totalSum = totalSum * 0.75;
        }

        totalSum = totalSum * 0.9;


        if(totalSum >= tripPrice) {
            double left = totalSum - tripPrice;
            System.out.printf("Yes! %.2f lv left.", left);
        } else if(tripPrice > totalSum) {
            double more = tripPrice - totalSum;
            System.out.printf("Not enough money! %.2f lv needed.", more);
        }
    }
}
