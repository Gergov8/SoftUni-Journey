package uroci.urok_01;

import java.util.Scanner;

public class PetShop_08 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Double dogFood = Double.parseDouble(scanner.nextLine()) * 2.50;
        Double catFood = Double.parseDouble(scanner.nextLine()) * 4.0;

        Double price = dogFood + catFood;

        System.out.println(price + " lv.");
    }
}
