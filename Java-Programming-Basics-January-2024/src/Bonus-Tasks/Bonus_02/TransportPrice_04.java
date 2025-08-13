package dop.Dop_02;

import java.util.Scanner;

public class TransportPrice_04 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int km = Integer.parseInt(scanner.nextLine());
        String timeOfDay = scanner.nextLine();

        if (km < 20) {
            if (timeOfDay.equals("day")) {
                System.out.printf("%.2f", 0.70 + (km * 0.79));
            } else {
                System.out.printf("%.2f", 0.70 + (km * 0.90));
            }

        } else if (km < 100) {
            System.out.printf("%.2f", km * 0.09);
        } else {
            System.out.printf("%.2f", km * 0.06);
        }




    }
}
