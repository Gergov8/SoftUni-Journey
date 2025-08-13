package uprajneniq.Upr_03;

import java.util.Scanner;

public class Cinema_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String projections = scanner.nextLine();
        int rolls = Integer.parseInt(scanner.nextLine());
        int columns = Integer.parseInt(scanner.nextLine());

        int totalPlaces = rolls * columns;

        double totalPrice = 0;
        if(projections.equals("Premiere")) {
            totalPrice = 12 * totalPlaces;
        } else if(projections.equals("Normal")) {
            totalPrice = 7.50 * totalPlaces;
        } else {
            totalPrice = 5.00 * totalPlaces;
        }

        System.out.printf("%.2f", totalPrice);
        System.out.printf("%nleva");
    }
}
