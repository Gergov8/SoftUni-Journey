package Lessons.Lessons_04;

import java.util.Scanner;

public class Orders_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String food = scanner.nextLine();
        int count = Integer.parseInt(scanner.nextLine());

        price(food, count);
    }

    public static void price(String food, int count) {
        if (food.equals("coffee")) {
            System.out.printf("%.2f",count * 1.50);
        } else if (food.equals("water")) {
            System.out.printf("%.2f",count * 1.00);
        } else if (food.equals("coke")) {
            System.out.printf("%.2f",count * 1.40);
        } else if (food.equals("snacks")) {
            System.out.printf("%.2f",count * 2.00);
        }
    }
}
