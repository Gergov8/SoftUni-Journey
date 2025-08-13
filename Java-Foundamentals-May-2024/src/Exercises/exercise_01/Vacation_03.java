package Exercises.exercise_01;

import java.util.Scanner;

public class Vacation_03 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int peopleCount = Integer.parseInt(scanner.nextLine());
        String groupType = scanner.nextLine();
        String day = scanner.nextLine();

        double price = 0.00;
        if (groupType.equals("Students")) {
            if (day.equals("Friday")) {
                price = 8.45 * peopleCount;
            } else if (day.equals("Saturday")) {
                price = 9.80 * peopleCount;
            } else if (day.equals("Sunday")) {
                price = 10.46 * peopleCount;
            } 
            if (peopleCount >= 30) {
                price = price * 0.85;
            }
        } else if (groupType.equals("Business")) {
            if (day.equals("Friday")) {
                price = 10.90 * peopleCount;
            } else if (day.equals("Saturday")) {
                price = 15.60 * peopleCount;
            } else if (day.equals("Sunday")) {
                price = 16 * peopleCount;
            }
            if (peopleCount >= 100 && day.equals("Friday")) {
                price = 10.90 * (peopleCount - 10);
            } else if (peopleCount >= 100 && day.equals("Saturday")) {
                price = 15.60 * (peopleCount - 10);
            } else if (peopleCount >= 100 && day.equals("Sunday")) {
                price = 16 * (peopleCount - 10);
            }
        } else if (groupType.equals("Regular")) {
            if (day.equals("Friday")) {
                price = 15 * peopleCount;
            } else if (day.equals("Saturday")) {
                price = 20 * peopleCount;
            } else if (day.equals("Sunday")) {
                price = 22.50 * peopleCount;
            }
            if (peopleCount >= 10 && peopleCount <= 20) {
                price = price * 0.95;
            }
        }
        System.out.printf("Total price: %.2f", price);
    } 
}
