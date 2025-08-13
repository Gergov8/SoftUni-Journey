package dop.EXAMCHE_01;

import java.util.Scanner;

public class BestPlayer_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();
        double topGoals = Integer.MIN_VALUE;
        String bestPlayer = "";

        while (!name.equals("END")) {
            int goals = Integer.parseInt(scanner.nextLine());

            if (goals > topGoals) {
                topGoals = goals;
                bestPlayer = name;
            }
            if (topGoals >= 10) {
                break;
            }
            name = scanner.nextLine();
        }

        System.out.printf("%s is the best player!%n", bestPlayer);
       if (topGoals >= 3) {
        System.out.printf("He has scored %.0f goals and made a hat-trick !!!", topGoals);
        } else {
           System.out.printf("He has scored %.0f goals.", topGoals);
       }
    }
}
