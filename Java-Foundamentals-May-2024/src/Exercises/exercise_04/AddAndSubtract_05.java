package Exercises.exercise_04;

import java.util.Scanner;

public class AddAndSubtract_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = Integer.parseInt(scanner.nextLine());
        int b = Integer.parseInt(scanner.nextLine());
        int c = Integer.parseInt(scanner.nextLine());

        int sum = sum(a, b);
        int subtract = subtract(sum, c);

        System.out.println(subtract);

    }

    public static int sum(int a, int b) {
        int sum1 = a + b;

        return sum1;
    }

    public static int subtract(int sum, int c) {
        int subtract1 = sum - c;
        return subtract1;
    }
}
