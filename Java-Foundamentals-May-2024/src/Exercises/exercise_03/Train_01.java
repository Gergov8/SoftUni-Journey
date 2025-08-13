package Exercises.exercise_03;

import java.util.Scanner;

public class Train_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());

        int[] wagons = new int[n];

        int sum = 0;
        for (int i = 0; i < n; i++) {
            wagons[i] = Integer.parseInt(scanner.nextLine());
            sum += wagons[i];
            System.out.print(wagons[i] + " ");
        }

        System.out.printf("%n%d", sum);
    }
}
