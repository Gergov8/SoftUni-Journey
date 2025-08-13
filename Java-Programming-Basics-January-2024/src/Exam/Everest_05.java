package EXAM;

import java.util.Scanner;

public class Everest_05 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String yesOrNo = scanner.nextLine();
        int climbedMetres;

        int totalDays = 1;
        int totalMetersClimbed = 5364;
        while (!yesOrNo.equals("END")) {

            climbedMetres = Integer.parseInt(scanner.nextLine());
            switch (yesOrNo) {
                case "Yes":
                    totalDays++;
                    totalMetersClimbed = totalMetersClimbed + climbedMetres;
                    break;
                case "No":
                    totalMetersClimbed = totalMetersClimbed + climbedMetres;
            }

            if (totalMetersClimbed >= 8848) {
                System.out.printf("Goal reached for %d days!", totalDays);
                return;
            }
            if (totalDays < 5) {
                yesOrNo = scanner.nextLine();
            }
            else if (totalDays == 5) {
                System.out.printf("Failed!%n%d", totalMetersClimbed);
                return;
            }
        }

        System.out.printf("Failed!%n%d", totalMetersClimbed);

    }

}


