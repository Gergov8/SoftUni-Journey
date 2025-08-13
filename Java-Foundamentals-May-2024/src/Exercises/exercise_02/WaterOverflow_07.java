package Exercises.exercise_02;

import java.util.Scanner;

public class WaterOverflow_07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int capacity = 255;
        int countPour = Integer.parseInt(scanner.nextLine());

        int sum = 0;
        while (countPour > 0 ) {
            int pour = Integer.parseInt(scanner.nextLine());
            sum += pour;
            if (sum >= capacity) {
                System.out.println("Insufficient capacity!");
                sum = sum - pour;
            }
            countPour--;
        }
        System.out.println(sum);
    }
}
