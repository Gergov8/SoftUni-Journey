package uprajneniq.upr_04;

import java.util.Scanner;

public class CleverLily_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());
        double x = Double.parseDouble(scanner.nextLine());
        int p = Integer.parseInt(scanner.nextLine());

        int gameCount = 0;
        int moneyCount = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
               moneyCount = (moneyCount + i * 5) - 1;
           } if(i % 2 != 0) {
               gameCount++;
           }
        }

        int totalGames = p * gameCount;
        int total = moneyCount + totalGames;
        double diff = Math.abs(total - x);

        if(total >= x) {
            System.out.printf("Yes! %.2f", diff);
        } else {
            System.out.printf("No! %.2f", diff);
        }




    }
}
