package Exercises.exercise_01;

import java.util.Scanner;

public class RageExpenses_11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int lostGamesCount = Integer.parseInt(scanner.nextLine());
        double headsetPrice = Double.parseDouble(scanner.nextLine());
        double mousePrice = Double.parseDouble(scanner.nextLine());
        double keyboardPrice = Double.parseDouble(scanner.nextLine());
        double displayPrice = Double.parseDouble(scanner.nextLine());

        double totalHead = Math.floor(lostGamesCount / 2);
        double totalMice = Math.floor(lostGamesCount / 3);
        double totalKey = Math.floor(lostGamesCount / 6);
        double totalDis = Math.floor(lostGamesCount / 12);

        double totalPrice = totalHead * headsetPrice + totalMice * mousePrice + totalKey * keyboardPrice + totalDis * displayPrice;

        System.out.printf("Rage expenses: %.2f lv.", totalPrice);
    }
}
