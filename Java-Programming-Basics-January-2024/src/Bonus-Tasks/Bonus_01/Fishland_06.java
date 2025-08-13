package dop.Dop_01;

import java.util.Scanner;

public class Fishland_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double mackerelPrice = Double.parseDouble(scanner.nextLine());
        double sprinklePrice = Double.parseDouble(scanner.nextLine());

        double kgBonito = Double.parseDouble(scanner.nextLine());
        double kgScad = Double.parseDouble(scanner.nextLine());
        double kgMussels = Double.parseDouble(scanner.nextLine());

        double bonitoPrice = kgBonito * ((60 * mackerelPrice) / 100 + mackerelPrice);
        double scadPrice = kgScad * ((80 * sprinklePrice) / 100 + sprinklePrice);

        double FullPrice = kgMussels * 7.50 + bonitoPrice + scadPrice;

        System.out.printf("%.2f", FullPrice);





    }
}
