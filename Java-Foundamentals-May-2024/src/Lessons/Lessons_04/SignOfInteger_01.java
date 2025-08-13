package Lessons.Lessons_04;

import java.util.Scanner;

public class SignOfInteger_01 {
    public static void main(String[] args) {

        number();

    }
    public static void number() {
        Scanner scanner = new Scanner(System.in);
        int num = Integer.parseInt(scanner.nextLine());
        if (num > 0) {
            System.out.println("The number " + num + " is positive.");
        } else if (num < 0) {
            System.out.println("The number " + num + " is negative.");
        } else {
            System.out.println("The number " + num + " is zero.");
        }
    }
}
