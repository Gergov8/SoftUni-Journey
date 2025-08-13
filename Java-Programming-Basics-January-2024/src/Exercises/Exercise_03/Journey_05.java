package uprajneniq.Upr_03;

import java.util.Scanner;

public class Journey_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double budget = Double.parseDouble(scanner.nextLine());
        String season = scanner.nextLine();

        double spendMoney = 0;
        String destination = "";
        String accommodationType = "";

        if(budget <= 100 && season.equals("summer")) {
            destination = "Bulgaria";
            accommodationType = "Camp";
            spendMoney = budget * 0.30;
        } else if(budget <= 100 && season.equals("winter")){
            destination = "Bulgaria";
            accommodationType = "Hotel";
            spendMoney = budget * 0.70;
        } else if(budget <= 1000 && season.equals("summer")) {
            destination = "Balkans";
            accommodationType = "Camp";
            spendMoney = budget * 0.40;
        } else if(budget <= 1000 && season.equals("winter")) {
            destination = "Balkans";
            accommodationType = "Hotel";
            spendMoney = budget * 0.80;
        } else {
            destination = "Europe";
            accommodationType = "Hotel";
            spendMoney = budget * 0.9;
        }

        System.out.printf("Somewhere in %s", destination);
        System.out.printf("%n%s - %.2f", accommodationType, spendMoney);

    }
}
