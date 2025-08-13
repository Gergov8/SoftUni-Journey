package dop.Dop_01;

import java.util.Scanner;

public class courierExpress_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double weightOfPackage = Double.parseDouble(scanner.nextLine());
        String typeOfService = scanner.nextLine();
        int kilometres = Integer.parseInt(scanner.nextLine());

        double price = 0;

        switch (typeOfService)
        {
            case "standard" :
                if (weightOfPackage <= 1.00) {
                    price = kilometres * 0.03;
                } else if (weightOfPackage < 10.00) {
                    price = kilometres * 0.05;
                } else if (weightOfPackage < 40.00) {
                    price = kilometres * 0.1;
                } else if (weightOfPackage < 90.00) {
                    price = kilometres * 0.15;
                } else if (weightOfPackage <= 150) {
                    price = kilometres * 0.2;
                }
                break;
            case "express" :
                if (weightOfPackage <= 1.00) {
                    price = (0.03 * kilometres) + (0.80 * 0.03 * weightOfPackage * kilometres);
                } else if (weightOfPackage < 10.00) {
                    price = (0.05 * kilometres) + (0.40 * 0.05 * weightOfPackage * kilometres);
                } else if (weightOfPackage < 40.00) {
                    price = (0.1 * kilometres) + (0.05 * 0.1 * weightOfPackage * kilometres);
                } else if (weightOfPackage < 90) {
                    price = (0.15 * kilometres) + (0.15 * 0.02 * weightOfPackage * kilometres);
                } else if (weightOfPackage <= 150) {
                    price = (0.2 * kilometres) + (0.2 * 0.01 * weightOfPackage * kilometres);
                }
        }

        System.out.printf("The delivery of your shipment with weight of %.3f kg. would cost %.2f lv.", weightOfPackage, price);
    }
}
