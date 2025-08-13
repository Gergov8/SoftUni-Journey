package Exercises.exercise_02;

import java.util.Scanner;

public class IntegerOperations_01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num1 = Integer.parseInt(scanner.nextLine());
        int add = Integer.parseInt(scanner.nextLine());
        int div = Integer.parseInt(scanner.nextLine());
        int multi = Integer.parseInt(scanner.nextLine());

        System.out.println((num1 + add) / div * multi);
    }
}
