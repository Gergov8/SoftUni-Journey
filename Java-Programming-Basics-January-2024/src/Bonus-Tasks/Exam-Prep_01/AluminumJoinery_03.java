package dop.EXAMCHE_01;

import java.util.Scanner;

public class AluminumJoinery_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countJoinery = Integer.parseInt(scanner.nextLine());
        String typeOfJoinery = scanner.nextLine();
        String typeOfDelivery = scanner.nextLine();

        if (countJoinery < 10) {
            System.out.println("Invalid order");
            return;
        }

        double price = 0;
        double priceWithDisc = 0;
        switch (typeOfJoinery) {
            case "90X130" : {

                price = 110 * countJoinery;

                if (countJoinery >= 30 && countJoinery <= 60) {
                    priceWithDisc = price - (price * 0.05);
                } else if (countJoinery > 60) {
                    priceWithDisc = price - (price * 0.08);
                }
                break;
            }
            case "100X150" : {

                price = 140 * countJoinery;

                if (countJoinery >= 40 && countJoinery <= 80) {
                    priceWithDisc = price - (price * 0.06);
                } else if (countJoinery > 80) {
                    priceWithDisc = price - (price * 0.1);
                }
                break;
            }
            case "130X180" : {

                price = 190 * countJoinery;

                if (countJoinery >= 20 && countJoinery <= 50) {
                    priceWithDisc = price - (price * 0.07);
                } else if (countJoinery > 50) {
                    priceWithDisc = price - (price * 0.12);
                }
                break;
            }
            case "200X300" : {

                price = 250 * countJoinery;

                if (countJoinery >= 25 && countJoinery <= 50) {
                    priceWithDisc = price - (price * 0.09);
                } else if (countJoinery > 50) {
                    priceWithDisc = price - (price * 0.14);
                }
                break;
            }
        }

        double totalPrice = 0;
        if (typeOfDelivery.equals("With delivery")) {
            totalPrice = 60 + priceWithDisc;
        } else if (typeOfDelivery.equals("Without delivery")) {
            totalPrice = 0 + priceWithDisc;
        }

        if (countJoinery > 99) {
            totalPrice = totalPrice - (totalPrice * 0.04);
        }

        System.out.printf("%.2f BGN", totalPrice);

    }
}
