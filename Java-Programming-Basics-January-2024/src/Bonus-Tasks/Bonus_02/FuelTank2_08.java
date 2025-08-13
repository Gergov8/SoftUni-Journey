package dop.Dop_02;

import java.util.Scanner;

public class FuelTank2_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String fuelType = scanner.nextLine();
        double litersFuel = Double.parseDouble(scanner.nextLine());
        String card = scanner.nextLine();

        double price = 0;
        if (fuelType.equals("Gasoline")) {
            if (card.equals("No")) {
                price = litersFuel * 2.22;
            } else {
                price = litersFuel * (2.22 - 0.18);
            }
        } else if (fuelType.equals("Gas")) {
            if(card.equals("No")) {
                price = litersFuel * 0.93;
            } else {
                price = litersFuel * (0.93 - 0.08);
            }
        } else if (fuelType.equals("Diesel")) {
            if(card.equals("No")) {
                price = litersFuel * 2.33;
            } else {
                price = litersFuel * (2.33 - 0.12);
            }
        }

        if (litersFuel >= 20 && litersFuel <= 25) {
            price = price * 0.92;
        } else if (litersFuel > 25) {
            price = price * 0.90;
        }

        System.out.printf("%.2f lv.", price);
    }
}
