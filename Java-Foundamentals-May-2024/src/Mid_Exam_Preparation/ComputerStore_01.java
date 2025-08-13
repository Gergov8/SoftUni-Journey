package Mid_Exam_Preparation;

import java.util.Scanner;

public class ComputerStore_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String parts = scanner.nextLine();

        Double priceWithoutTax = 0.0;
        Double withTax = 0.0;
        while (!parts.equals("regular") && !parts.equals("special")) {
            double currentPrice = Double.parseDouble(parts);
            if (currentPrice < 0) {
                System.out.println("Invalid price!");
                priceWithoutTax = priceWithoutTax - currentPrice;
                withTax = withTax - (currentPrice * 0.2);
            }
            priceWithoutTax += currentPrice;

            withTax += (currentPrice * 0.2);



            parts = scanner.nextLine();
        }
        double totalPrice = withTax + priceWithoutTax;
        if (parts.equals("special")) {
             totalPrice = (totalPrice) * 0.90;
        }
        if (priceWithoutTax == 0) {
            System.out.println("Invalid order!");
        } else {
            System.out.println("Congratulations you've just bought a new computer!");
            System.out.printf("Price without taxes: %.2f$%n", priceWithoutTax);
            System.out.printf("Taxes: %.2f$%n", withTax);
            System.out.println("-----------");
            System.out.printf("Total price: %.2f$", totalPrice);
        }
    }
}
