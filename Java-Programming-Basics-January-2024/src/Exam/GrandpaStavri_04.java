package EXAM;

import java.util.Scanner;

public class GrandpaStavri_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int days = Integer.parseInt(scanner.nextLine());;

        double totalDegrees = 0;
        double totalLiters = 0;
        for (int i = 1; i <= days; i++) {
            double liters = Double.parseDouble(scanner.nextLine());
            double degrees = Double.parseDouble(scanner.nextLine());


            degrees = degrees * liters;
            totalDegrees += degrees;
            totalLiters += liters;
        }

        double degreesAvg = totalDegrees / totalLiters;

        System.out.printf("Liter: %.2f%n", totalLiters);
        System.out.printf( "Degrees: %.2f%n", degreesAvg);
        if (degreesAvg <= 38) {
            System.out.println("Not good, you should baking!");
        } else if (degreesAvg <= 42) {
            System.out.println("Super!");
        } else {
            System.out.println("Dilution with distilled water!");
        }
    }
}
