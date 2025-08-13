package dop.Dop_02;

import java.util.Scanner;

public class FlowerShop_06 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int countMagnolias = Integer.parseInt(scanner.nextLine());
        int countHyacinth = Integer.parseInt(scanner.nextLine());
        int countRose = Integer.parseInt(scanner.nextLine());
        int countCactus = Integer.parseInt(scanner.nextLine());
        double presentPrice = Double.parseDouble(scanner.nextLine());

        double prices = countMagnolias * 3.25 + countHyacinth * 4.00 + countRose * 3.50 + countCactus * 8;
        double priceTax = prices * 0.95;

        if (priceTax >= presentPrice) {
            System.out.printf("She is left with %.0f leva.", Math.floor(Math.abs(priceTax - presentPrice)));
        } else {
            System.out.printf("She will have to borrow %.0f leva.", Math.ceil(Math.abs(priceTax - presentPrice)));
        }
    }
}
