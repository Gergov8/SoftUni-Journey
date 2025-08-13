package uprajneniq.upr_04;

import java.util.Scanner;

public class Oscars_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();
        double academyPoints = Double.parseDouble(scanner.nextLine());
        int countPointers = Integer.parseInt(scanner.nextLine());


        double sumAllPoints = academyPoints;

        for (int i = 1; i <= countPointers ; i++) {
            String examinerName = scanner.nextLine();
            double currentPoints = Double.parseDouble(scanner.nextLine());

            sumAllPoints += (examinerName.length() * currentPoints) / 2;

            if (sumAllPoints >= 1250.5) {
                System.out.printf("Congratulations, %s got a nominee for leading role with %.1f!", name, sumAllPoints);
                break;
            }

        }

         if (sumAllPoints < 1250.5) {
            double diff = 1250.5 - sumAllPoints;
            System.out.printf("Sorry, %s you need %.1f more!", name, diff);
        }

    }
}
