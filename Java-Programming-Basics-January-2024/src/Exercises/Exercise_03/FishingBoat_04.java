package uprajneniq.Upr_03;

import java.util.Scanner;

public class FishingBoat_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double budget = Double.parseDouble(scanner.nextLine());
        String season = scanner.nextLine();
        double fisherCount = Double.parseDouble(scanner.nextLine());

        double sPrice = 0;
        switch(season)
        {
            case "Spring" :
                sPrice = 3000;
                break;
            case "Summer" :
                sPrice = 4200;
                break;
            case "Autumn" :
                sPrice = 4200;
                break;
            case "Winter" :
                sPrice = 2600;
                break;
        }

        if(fisherCount <= 6) {
            sPrice = sPrice * 0.90;
        } else if(fisherCount >= 7 && fisherCount <= 11) {
            sPrice = sPrice * 0.85;
        } else {
            sPrice = sPrice * 0.75;
        }

       boolean isValid = season.equals("Spring") || season.equals("Summer") || season.equals("Winter");

        if(fisherCount % 2 == 0 && isValid) {
            sPrice = sPrice * 0.95;
        }

        double leftMore = Math.abs(budget - sPrice);

        if(budget >= sPrice) {
            System.out.printf("Yes! You have %.2f leva left.", leftMore);
        } else {
            System.out.printf("Not enough money! You need %.2f leva.", leftMore);
        }
    }
}
